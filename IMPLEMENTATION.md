# Local implementation pilot — 2026-12-01

Local pilot receives invitation/owner self-report events from the designated nextvoice-result-writer client only, with institution/audience/operation checks. It provides transparent distributions and response coverage. Self-report is not independently verified human benefit. Raw owner identity and internal notes are excluded.

Java 21 / Spring Boot uses the same pinned build/security foundation as NextVoice. Core license text and framework specification remain unchanged. NextID issuer, audience and institution are mandatory. API paths are `/api/nextresult/`; health is `/actuator/health`. Private credentials and generated runtime files stay outside Git.

Institution deployment from NextConfig:
```sh
bash harran.edu.tr/NextResult/run.sh up -d --build
```
Independent product build is `docker build -t hcc/nextresult:local .`; `bash run.sh up -d --build` uses compose.yaml with explicit private database/issuer/institution/network variables. API ports are loopback-bound and NextLife provides the common menu at `/nextresult`. Do not remove volumes during upgrades. See NextRoadmap NextVoice/LIFECYCLE-IMPLEMENTATION.md for final source/test evidence.
