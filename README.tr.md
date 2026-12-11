[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextResult — İnsan Merkezli Sonuç ve Etki Doğrulama

[İş akışı ve algoritma](docs/WORKFLOW.tr.md)

**NextLife modülü.**

![NextResult: İnsana etkileri değerlendirir](assets/module-cover.webp)

## NextLife’taki görevi

Geri bildirim ve diğer kanıtlarla insanlara sağlanan faydayı ve olası zararları değerlendirir.

### Kapsam ve güvenceler

Başlangıç koşullarını sonraki sonuçlarla karşılaştırır; olumsuz etkileri ve belirsizliği de inceler. İşin tamamlanması tek başına fayda kanıtı değildir.

## İlgili modüller

- [NextReport](https://github.com/human-centered-computing/nextreport/blob/main/README.tr.md) · Paylaşımı onaylanmış bulguları, özel ayrıntıları koruyarak raporlar.
- [NextAudit](https://github.com/human-centered-computing/nextaudit/blob/main/README.tr.md) · Kanıtı ve ilgili sürümü bağımsız olarak doğrular; onay kararı vermez.
- [NextApproval](https://github.com/human-centered-computing/nextapproval/blob/main/README.tr.md) · Yetkili insanın kararını incelenen proje sürümüyle ilişkilendirerek kaydeder.
- [NextVoice](https://github.com/human-centered-computing/nextvoice/blob/main/README.tr.md) · Bireysel geri bildirim ve deneyimleri toplar, sonrasında ne yapıldığının takibini sağlar.

## Mevcut dokümantasyon

> Bu özel depo Framework tanımından başlatılmıştır. Geliştirme, sürüm ve işletim hazırlığı ayrı inceleme gerektirir. Asıl Framework malzemesi ve geçmişi korunur.
>
> [Kaynak tanım](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.tr.md) · [Planlama ve analiz](https://github.com/human-centered-computing/nextroadmap/tree/main/NextResult)

> **Yerelleştirme standardı:** İngilizce esas, varsayılan ve yedek dildir; Almanca, Türkçe ve Arapça zorunlu seçilebilir çevirilerdir. Mevcut ek diller korunabilir. Bkz. [HCC politikası](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**Amaç:** NextResult, NextLife'ta geri bildirimlerin, kararların, görevlerin, projelerin ve katılımcı oylamaların **insanlar üzerinde oluşturduğu gerçek sonuçları değerlendiren, kanıtlarla doğrulayan ve izleyen** uygulama modülü olarak tasarlanacaktır. Temel sorumuz yalnızca “İş yapıldı mı?” değildir: **“İnsanın hayatında ne iyileşti, hakları korundu mu, kim yarar gördü ve kim zarar gördü?”**

**Mevcut durum:** Yalnızca mimari ve belgelendirme hazırdır. Bu depoda çalışan NextResult servisi, API, veritabanı, otomatik değerlendirme veya kurumsal entegrasyon henüz yoktur.

## Modül ilişkileri

![NextResult: İnsana etkileri değerlendirir. Yayıma uygun bulgular.](assets/module-relationships.tr.svg)

## Depo ve modül bağımlılıkları

- **Bağımsız ürün deposu:** [NextResult](https://github.com/human-centered-computing/nextresult)
- [Framework depo kataloğu](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.tr.md)

**İlgili modüller ve depolar (tasarım bağlantılarıdır; çalışan entegrasyon kanıtı değildir):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.tr.md)
- [NextVote](https://github.com/human-centered-computing/nextvote) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.tr.md)
- [NextProject](https://github.com/human-centered-computing/nextproject) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.tr.md)
- [NextAudit](https://github.com/human-centered-computing/nextaudit) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAudit/README.tr.md)

## Faaliyet, çıktı ve insani sonuç arasındaki fark

- **Faaliyet:** Kurumun yanıt vermesi, oylama yapması, görev ataması veya proje başlatması.
- **Çıktı:** Yanıtın iletilmesi, bir görevin tamamlanması, uygulamanın teslim edilmesi.
- **İnsan merkezli sonuç:** Etkilenen kişilerin sorununun gerçekten azalması, hizmete daha adil erişmesi, yükünün hafiflemesi, haklarının korunması veya kalıcı iyileşme yaşaması.
- **Olumsuz etki:** Bir grubun dışlanması, mahremiyetin zarar görmesi, eşitsizlik veya yeni mağduriyet oluşması.

**Yanıt, tamamlanan görev, oy ve proje sayısı tek başına başarı kanıtı değildir.** Ölçülmeyen etkiyi ölçülmüş gibi göstermeyeceğiz; belirsizlik ve alternatif nedenleri açıkça koruyacağız.

## NextLife içindeki yeri

```text
NextVoice: bireysel geri bildirim + bireysel insan merkezli ölçüm
  └─ Gerçek geri bildirim için üç ayrı kurumsal değerlendirme:
       1. Yanıt ve bilgilendirme
       2. Gerekiyorsa NextTask görevi
       3. Gerekiyorsa ve onaylanırsa NextProject dönüşümü

NextVote (ayrı): toplu bilgi/anket + yetkili oy/karar
NextTask / NextProject: uygulamanın doğrulanabilir kanıtları
                       ↓
NextResult: hukuka ve ölçüme uygun kanıtların birlikte analizi
  bireysel deneyimler + toplu veriler + kurum kayıtları
  AI destekli ön analiz → insanlarca yarar/hak/zarar incelemesi
  onaylı algoritma sürümü → belirsizlik ve tekrar ölçüm
                       ↓
Korunan vaka raporu → hukuk/gizlilik denetimi → güvenli kamusal sonuç
                       ↘ bulgular bireylere ve kurumlara geri bildirilir
```

**NextResult, her başvuru için otomatik açılan dördüncü işlem değildir; tüm modüllerin sonuçlarını değerlendiren ortak bir yapıdır.** Her geri bildirimin üç etki alanı — bilgilendirme, gerekli görev ve gerekli dönüşüm projesi — ayrı ayrı değerlendirilmeye devam eder. NextResult bunların ortaya çıkardığı sonuçları, etki düzeyi ve riskle orantılı biçimde inceler.

## NextVoice ve NextVote verileriyle insan–yapay zekâ ortak değerlendirmesi

**NextVoice iki tür bireysel veri sağlar:** (1) sorun, ihtiyaç, itiraz ve çözüm önerileri; (2) gerektiğinde **insan merkezli başlangıç/izlem ölçümleri**, bireysel deneyim, zaman ve mali yük, erişim, haklar, olası zarar ve yaşam kalitesindeki değişim. **NextVote iki ayrı amaçla çalışır:** (1) belirlenen kişi veya gruplardan **toplu bilgi/anket** toplama; (2) ilgili hukukî ve kurumsal yetkiyle **oy/karar** toplama. NextTask, NextProject ve doğrulanmış kurum kayıtları, müdahalenin yapıldığına ilişkin ek kanıtları sunar.

NextResult, bu kaynakları **hukuka ve ölçüm yöntemine uygun koşullarda** birlikte değerlendirir. Anket cevabı otomatik bağlayıcı oy değildir; gizli bireysel oylar tanımlanabilir deneyim kayıtlarına bağlanmaz. Toplu görüşler örneklem yanlılığına karşı incelenir.

[İnsan ve yapay zekâ ortaklığıyla sürekli geliştirilen değerlendirme algoritması](EVALUATION_ALGORITHM.tr.md) önerimiz: **insanlarla hedefi/ölçütü belirle → kanıtları topla ve doğrula → yapay zekâyla çok boyutlu ön analiz yap → insanlarla karşı kanıt, hak ve zarar denetimi gerçekleştir → gerekçeli sonuç ve belirsizliği kaydet → düzeltme ve tekrar ölçüm yap → yeni algoritma sürümünü bağımsız test ve insan onayıyla devreye al.** Algoritma kendi değişikliklerini otomatik onaylayıp uygulayamaz; sürüm, kalite testi ve geri alma mekanizması gerekir.

**Bir yapay zekâ puanı insan faydasının kanıtı değildir.** Müdahale öncesi koşullar, mümkünse karşılaştırma, bireylerin yaşanmış deneyimleri, farklı grupların sonuçları, olası zararlar ve bağımsız doğrulama gerekir. Yalnızca gizlilik ve hukuk denetimi sonrası uygun anonim/toplulaştırılmış sonuçlar yayımlanabilir.

## Önerilen değerlendirme süreci

1. **Kaynağı belirle:** Geri bildirim, NextVote kararı, NextTask görevi veya NextProject projesini ve kurumun yetkili sorumlusunu ilişkilendir.
2. **İnsani hedefi tanımla:** Etkilenen kişiler kim, çözülmesi gereken sorun nedir, gerçek iyileşme ve olası zarar nasıl tanımlanır?
3. **Başlangıç durumunu kaydet:** Müdahale **öncesi** veriyi güvenilir ve hukuka uygun kaynaklardan al; başlangıç verisi yoksa açıkça belirt.
4. **Kanıt topla:** İzinli ve erişilebilir katılım yöntemleriyle insanların deneyimlerini; uygun kurumsal ölçümlerle birlikte değerlendir. Özellikle dezavantajlı grupları gözden kaçırma.
5. **İncele ve doğrula:** Öncesi/sonrası durumu, alternatif nedenleri, belirsizliği, eşitsizlikleri, hakları ve tekrarlanan sorunları birlikte değerlendir. Karar sorumluluğu insanda kalır.
6. **Geri bildirim ve düzeltme:** Gerekçeli sonucu kaydet; gerekiyorsa **devam, düzeltme, yeniden tasarım, duraklatma veya sonlandırma** öner. Kaynak başvuruya sonucu bildir ve yeniden inceleme tarihi belirle.

**İnsan hakları ortalama memnuniyet puanına indirgenemez.** Ciddi bir hak ihlali, yüksek toplam fayda gerekçesiyle görmezden gelinemez. Yapay zekâ, insanların haklarına ilişkin nihai karar mercii olamaz.

## Önerilen sonuç kayıt modeli

- `result_id`, `source_type`, `source_id` ve ilişkili geri bildirim/görev/proje/oylama kayıtları;
- kurum, yetkili sorumlu, etkilenen gruplar, hukukî dayanak ve erişim yetkileri;
- beklenen insani fayda, başlangıç koşulları, göstergeler ve değerlendirme dönemi;
- kanıt bağlantıları, ölçüm yöntemleri, paydaş anlatıları, belirsizlik ve sınırlılıklar;
- insan hakları, erişilebilirlik, eşitlik, zarar, itiraz ve muhalif değerlendirmeler;
- değerlendirmeyi yapan yetkili kişi, gerekçeli sonuç, düzeltme görevi ve yeniden kontrol tarihi;
- veri koruma, saklama, denetim ve rapor görünürlük kayıtları.

Örnek durumlar: **değerlendirilmedi**, **değerlendirme planlandı**, **inceleniyor**, **kanıt yetersiz**, **iyileşme kanıtla destekleniyor**, **karma sonuç**, **zarar destekleniyor**, **yeniden inceleme gerekli**.

## Anonim insan merkezli sonuçların kamuya açıklanması

NextResult'da **iki ayrı veri alanı** bulunması planlanır: (1) yalnızca yetkili kurum ve değerlendiricilerin erişebileceği kişisel veri, ham kanıt ve ayrıntılı sonuçlar; (2) hukuken uygun ve yeniden tanımlama riski denetlenmiş **anonim/toplulaştırılmış kamusal sonuçlar**. Kamuya açık kayıtlar, bireylerin başvuru numaralarını, gizli oylarını veya kişisel bilgilerine ulaşmayı sağlayan eşleştirmeleri içermeyecektir.

**Yayın süreci:** Hukuki amaç ve yetki → veri minimizasyonu → küçük gruplar ve dış veriyle eşleştirme dâhil **yeniden tanımlama risk analizi** → güvenli toplulaştırma/genelleştirme/bastırma → içerik, insan hakları ve doğruluk denetimi → **yetkili insan onayı** → sürümlü yayın, itiraz ve düzeltme. Yeterince güvenli bir anonim çıktı sağlanamıyorsa **tekil vaka kamuya yayımlanmaz**. Yalnızca isim silmek veya hash kullanmak anonimleştirme değildir.

**Yayın ilkeleri:** [PUBLICATION_POLICY.tr.md](PUBLICATION_POLICY.tr.md) · [EN](PUBLICATION_POLICY.tr.md) · [DE](PUBLICATION_POLICY.de.md). **Henüz çalışan bir anonim yayın altyapısı yoktur.** NextResult kamusal ham başvuru arşivi değildir; gerçek etkilerin incelenmesi ve yalnızca güvenli sonuçların paylaşılması için planlanmıştır.

## Modüllerle görev ayrımı

| Yapı | Sorumluluk |
| --- | --- |
| **NextVoice (planlanan)** | Bireylerden geri bildirim almak ve yetkili sonuç bilgisini geri iletmek |
| [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.tr.md) | Danışma ve izin verilen oylamalarda katılımın ve kararın etkisini izlemek; oy gizliliğini korumak |
| [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.tr.md) | Operasyonel görevleri tamamlamak ve işin yapıldığına ilişkin kanıtları sunmak |
| [NextProject](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.tr.md) | Dönüşüm projesini yürütmek, kilometre taşlarını ve sonuç hedeflerini yönetmek |
| **NextResult** | İnsan merkezli sonuç kanıtlarını, bağımsız/insan denetimli değerlendirmeyi ve düzeltici önerileri ilişkilendirmek |
| [NextReport](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextReport/README.tr.md), [NextLog](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextLog/README.tr.md), [NextApproval](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.tr.md) | Gelecekte raporlama, denetim geçmişi ve yetkili onay mekanizmaları |

## Bilimsel dayanak ve gelişim

[NextAgora — İnsan Merkezli Etki Değerlendirmesi](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.tr.md) konusundaki tartışmalar ve [vaka değerlendirme şablonu](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.tr.md), NextResult'ın araştırma temelidir. [Murat ve İbrahim'in ortak makalesi](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/README.tr.md) bu modeli henüz **öneri niteliğinde** ele alabilir; tamamlanmış bir sistem veya kanıtlanmış başarı olarak sunulmamalıdır.

Tartışma ve bilimsel değerlendirme NextAgora'da, uygulama mimarisi burada geliştirilecektir. Yeni alt klasörler için açıklayıcı README ve üst dizinden bağlantı zorunludur. Katılımcı hakları, mahremiyet, gizlilik, erişilebilirlik, itiraz hakkı ve insan denetimi temel koşullardır.

**İlk geliştirme adımı:** İlgili insanlarla birlikte sonuç veri modelini, kanıt ölçütlerini, hukuki güvenceleri ve değerlendirme yetkilerini tanımlamak; ardından yetkili ve sınırlı bir pilot geliştirmek.

[NextLife ana sayfa](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.tr.md) · [İnsan Merkezli Etki Değerlendirmesi tartışması](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.tr.md)

## 2026-12-01 local pilot

Local pilot receives invitation/owner self-report events from the designated nextvoice-result-writer client only, with institution/audience/operation checks. It provides transparent distributions and response coverage. Self-report is not independently verified human benefit. Raw owner identity and internal notes are excluded. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.
