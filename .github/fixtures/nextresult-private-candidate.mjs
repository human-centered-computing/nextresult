import assert from 'node:assert/strict';
import {createServer} from 'node:http';
import {generateKeyPairSync, sign, randomUUID, createPrivateKey} from 'node:crypto';
import {writeFileSync, readFileSync} from 'node:fs';

const institution='a5bbb209-9809-5982-b8a2-293ab3fd986b';
const other='e3c47f83-f16b-5b3f-9275-6171d708ce03';
const issuer='https://identity.example.invalid/realms/placeholder-only';
const app='http://nextresult:8105';
const audience='nextresult-api';
const keypath='/tmp/fixture-private.pem', kid='fixture-key';

if (process.argv[2] === 'serve') {
  const {publicKey, privateKey} = generateKeyPairSync('rsa',{modulusLength:2048});
  writeFileSync(keypath,privateKey.export({type:'pkcs8',format:'pem'}),{mode:0o600});
  const jwk={...publicKey.export({format:'jwk'}),kid,use:'sig'};
  createServer((req,res) => {
    if(req.method==='GET' && req.url==='/jwks'){
      res.writeHead(200,{'content-type':'application/json'}).end(JSON.stringify({keys:[jwk]}));
    } else res.writeHead(404).end();
  }).listen(19090,'0.0.0.0');
} else if (process.argv[2] === 'check') {
  const priv=createPrivateKey(readFileSync(keypath));
  const now=()=>Math.floor(Date.now()/1000);
  const enc=o=>Buffer.from(JSON.stringify(o)).toString('base64url');
  function token({tenant=institution, aud=audience, roles=['nextresult.view'], client='nextlife-web'}={}) {
    const data=enc({alg:'RS256',kid})+'.'+enc({
      sub:'synthetic-result-role',iss:issuer,aud:[aud],exp:now()+120,
      institution_id:tenant,realm_access:{roles},azp:client
    });
    return data+'.'+sign('RSA-SHA256',Buffer.from(data),priv).toString('base64url');
  }
  async function call(path,expected,{bearer,body}={}) {
    const headers={}; if(bearer) headers.authorization='Bearer '+bearer;
    if(body!==undefined) headers['content-type']='application/json';
    const r=await fetch(app+path,{method:body===undefined?'GET':'POST',headers,redirect:'error',
      signal:AbortSignal.timeout(5000),body:body===undefined?undefined:JSON.stringify(body)});
    assert.equal(r.status,expected,path+' status');
    const raw=await r.text(); return raw ? JSON.parse(raw) : null;
  }
  let ready=false;
  for(let i=0;i<60;i++){
    try{const h=await call('/actuator/health',200);if(h.status==='UP'){ready=true;break;}}catch{}
    await new Promise(r=>setTimeout(r,1000));
  }
  assert(ready,'production app health and PostgreSQL readiness');
  const summary='/api/nextresult/summary', assessments='/api/nextresult/assessments',
    ingest='/api/nextresult/assessments/events', reader=token(), writer=token({
      roles:['nextresult.ingest'],client:'nextvoice-result-writer'
    });
  await call(summary,401);
  await call(summary,401,{bearer:token({aud:'another-synthetic-api'})});
  await call(summary,403,{bearer:token({tenant:other})});
  await call(summary,403,{bearer:token({roles:[]})});

  const shared={institutionId:institution,assessmentId:randomUUID(),feedbackId:randomUUID(),solutionVersion:1,
    scale:'NV-USEFULNESS-1-10-v1',method:'HUMAN_SELF_REPORT',invitedAt:'2026-12-01T12:00:00Z'};
  const invitation={...shared,eventId:randomUUID(),type:'voice.closure_invited.v1',
    closureDecision:'REQUESTED',ratingStatus:'INVITED',score:null,answeredAt:null,revision:0};
  const answered={...shared,eventId:randomUUID(),type:'voice.benefit_assessed.v1',
    closureDecision:'CONFIRMED',ratingStatus:'RESPONDED',score:8,answeredAt:'2026-12-01T13:00:00Z',revision:1};
  const withdrawn={...answered,eventId:randomUUID(),type:'voice.benefit_withdrawn.v1',
    ratingStatus:'WITHDRAWN',score:null,revision:2};
  await call(ingest,403,{bearer:token({roles:['nextresult.ingest']}),body:invitation});
  await call(ingest,403,{bearer:writer,body:{...invitation,institutionId:other}});
  await call(ingest,403,{bearer:writer,body:{...answered,method:'AI_GENERATED'}});
  for (const event of [invitation,invitation,answered,answered]){
    const receipt=await call(ingest,200,{bearer:writer,body:event});
    assert.equal(receipt.accepted,true);
    assert.equal(receipt.eventId,event.eventId);
  }
  const before=await call(summary,200,{bearer:reader});
  assert.equal(before.evidenceLevel,'SELF_REPORTED_USEFULNESS');
  assert.equal(before.independentlyVerified,false);
  assert.equal(before.counts.invitations,1);
  assert.equal(before.counts.rated,1);
  await call(ingest,409,{bearer:writer,body:{...answered,score:9}});
  await call(ingest,200,{bearer:writer,body:withdrawn});
  await call(ingest,200,{bearer:writer,body:{...answered,eventId:randomUUID(),revision:0}});
  const rows=await call(assessments,200,{bearer:reader});
  assert.equal(rows.length,1);
  assert.equal(rows[0].rating_status,'WITHDRAWN');
  assert.equal(rows[0].score,null);
  assert.equal(rows[0].revision,2);
  const after=await call(summary,200,{bearer:reader});
  assert.equal(after.counts.rated,0);
  assert.equal(after.independentlyVerified,false);
  console.log('Real pinned NextResult: PostgreSQL startup, signed scope and dedicated producer, idempotent self-report, conflict/withdrawal and no ghost scores in aggregates passed.');
} else throw new Error('expected serve or check');
