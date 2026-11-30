# NextResult — İnsan ve Yapay Zekâ İş Birliğiyle Etki Değerlendirme Algoritması (Tasarım)

[English](EVALUATION_ALGORITHM.md) · [Türkçe](EVALUATION_ALGORITHM.tr.md) · [Deutsch](EVALUATION_ALGORITHM.de.md)

**Durum:** İnsan ve yapay zekânın birlikte geliştirip sürekli iyileştireceği algoritmanın **tasarım protokolü**. Henüz geliştirilmiş, eğitilmiş, saha verisiyle doğrulanmış ya da nedensel etkiyi kanıtlayan bir algoritma değildir. [NextResult](README.tr.md) · [Araştırma tasarımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/research-design.md) · [Anonim yayın politikası](PUBLICATION_POLICY.tr.md)

## Amaç ve veri kaynakları

**Yanıtın, görevin, projenin veya kararın insanların hayatında ne ölçüde iyileşme ya da zarar oluşturduğunu**, katılımcıların deneyimleri ve bağımsız kanıtlarla ortaya koymak. Kurumsal işlem tamamlanmasını veya yapay zekâ çıktısını tek başına başarı kanıtı saymamak.

| Kaynak | Alınacak veri | Rol |
| --- | --- | --- |
| **NextVoice** | Sorun/önerilerin yanı sıra bireylerin **müdahale öncesi ve sonrası** yapılandırılmış göstergeleri, deneyimleri, itirazları, yarar/zarar anlatımları | **Bireysel düzeyde** yaşanan değişim ve farklılıklar |
| **NextVote — toplu bilgi** | Hedef gruplara uygulanan ortak sorular, anketler, ihtiyaç ölçümleri, zaman içindeki karşılaştırmalar | **Topluluk düzeyindeki** dağılım ve deneyimler; bağlayıcı oy değil |
| **NextVote — karar/oy** | Yetkili seçmen/katılımcı grubu, oylama sorusu, usul ve hukuken paylaşılabilir karar bilgisi | Katılım ve karar sürecinin kanıtı; **bireysel gizli oylar kişisel etki tahminine bağlanmaz** |
| **NextTask / NextProject ve kurum kayıtları** | Yapılan faaliyetler, tarih, hizmet göstergesi, tekrarlayan sorun, uygulama doğrulaması | Müdahalenin gerçekleştiği kanıtı; tek başına insan yararı değildir |
| **Bağımsız denetim ve etkilenen bireyler** | Yerinde doğrulama, hak/erişilebilirlik kontrolü, karşı kanıtlar, itirazlar | Yanlış sonuçları eleştirme ve değerlendirmeyi düzeltme |

## Önerilen değerlendirme algoritması

1. **İnsanlarla araştırma sorusunu belirle:** Müdahale, etkilenenler, beklenen iyileşme, olası zarar, hak sınırları, sorumlu kurum ve ölçüm zamanını tanımla. Ölçütleri mümkünse etkilenen bireylerle geliştir.
2. **Veri toplama ve amaç ayrımı:** NextVoice'un kişisel bildirim/ölçüm verisini, NextVote'un grup anketini ve gizli oylarını, kurum kayıtlarını farklı yetkilerle yönet. Uygun hukukî dayanak, etik denetim, erişilebilirlik ve gönüllülük koşullarını sağla.
3. **Kaynak ve kalite kontrolü:** Soruların sürümü, grup seçimi, cevaplamama oranı, eksik veri, tutarsızlık, temsil hatası ve diğer olası yanlılıkları kaydet. **Gizli bireysel oy tercihlerini kişisel deneyim kayıtlarıyla eşleştirme.**
4. **Başlangıç ve karşılaştırma:** Müdahaleden önceki durumu, mümkünse kıyas grubunu veya uygun zaman serisini belirle. Yalnızca **önce/sonra değişimi nedensel kanıt sayma**.
5. **Yapay zekâ destekli analiz:** Metinlerin çevrilmesi, nitel verinin kodlanması, benzer görüşlerin kümelenmesi, aykırılık ve eksik veri işaretlenmesi, olası göstergelerin önerilmesi, kanıt ve belirsizlik özetinin çıkarılması. Yapay zekâ nihai hukuki veya sosyal etki kararını vermez.
6. **İnsanlarla doğrulama:** Katılımcılar, ilgili alan uzmanları, hukuk/insan hakları inceleyicileri karşı görüşleri, alternatif açıklamaları, azınlıklara etkileri ve beklenmeyen zararları inceler. Sonuçların onayı insandadır.
7. **Çok boyutlu sonuç:** Hizmete erişim, zaman, mali yük, güvenlik, yaşam kalitesi, adalet, haklar ve kalıcılık gibi alanları **ayrı ayrı**, kanıt düzeyi ve belirsizlikle raporla. Ciddi hak ihlallerini tek bir yüksek toplam puana gizleme.
8. **İyileştirme ve takip:** Devam, düzeltme, yeniden tasarlama, duraklatma veya sonlandırma öner; yetkili insanlar karar verir, sonuç yeniden ölçülür.
9. **Güvenli yayın:** [Anonim sonuç yayın politikası](PUBLICATION_POLICY.tr.md) doğrultusunda özel kayıtları kamuya açık sonuçlardan ayır. Yalnızca yeniden kimliklendirme riski değerlendirilmiş ve yetkili tarafından onaylanmış güvenli sonuçları yayımla.

## Önerilen veri modeli

- **Vaka:** `result_id`, `intervention_refs`, etkilenen nüfus/grup, başlangıç ölçümü, hedeflenen insani sonuç ve değerlendirme dönemi.
- **Kanıt:** `voice_measurement_refs`, `vote_group_survey_refs`, `vote_decision_ref` (yalnızca izin verilen karar bilgisi), `task_project_evidence_refs`, bağımsız ölçüm, yöntem ve eksik veriler.
- **Algoritma sürümü:** `algorithm_version`, `questionnaire_version`, `model_or_rule_id`, test/validasyon bulguları ve bilinen sınırlar.
- **İnsan tarafından onaylanmış sonuç:** Boyut bazlı değişim ve olası zarar, güven/kanıt düzeyi, itiraz, insan değerlendirmesi, sorumluluk ve düzeltici karar.
- **Kamusal yayın:** İç kimliklerden ayrı `public_release_id`, anonimleştirme risk kontrolü, yetkili yayın onayı, sürüm ve geri çekme kaydı.

## İnsan ve yapay zekâ ile **sürekli algoritma geliştirme döngüsü**

1. **Yeni ihtiyaç:** Kullanıcı geri bildirimi, saha gözlemi, hatalı sınıflandırma, eşitsizlik veya hukuki değişim geliştirme önerisi oluşturur.
2. **Değişiklik kaydı:** Önerilen algoritma/soru değişikliğinin amacı, veri kaynakları, olası yarar ve zararları, etkilenen grup ve sürümleri kayıt altına alınır.
3. **Bağımsız test:** Önceki sürümle karşılaştırma, mümkünse görülmemiş test vakaları, farklı gruplarda hata ve adalet ölçümleri, gizlilik ve hak denetimi yapılır.
4. **İnsan onayı:** Teknik uzmanlar, ilgili bireyler ve hukuk/insan hakları inceleyicileri sonuçları inceler. **Yapay zekâ kendi güncellemesini otomatik onaylayıp yayınlayamaz.**
5. **Sürümleme ve geri alma:** Yetkiyle sınırlı kullanıma alınır; sürüm, karar gerekçesi ve geri alma imkânı korunur. Etki yorumu değişirse önceki sonuçlar yeniden incelenir.
6. **Öğrenilenin paylaşılması:** Yöntem, test ve doğrulama sonuçları ancak hukuka uygun ve kimlik açığa çıkarmayan ölçüde yayımlanır.

## Örnek karar akışı (çalışan kod değildir)

```text
Yetkili müdahale/vaka için:
  İnsani hedefi ve hak güvencelerini ilgili kişilerle belirle
  NextVoice bireysel etki verilerini ve NextVote toplu ölçümlerini al
  Kurumsal işlem kanıtlarını, başlangıç ve takip ölçümlerini ekle
  Hukuki erişimi, kaynak doğruluğunu, örneklem ve eksik veriyi incele
  Yapay zekâ kanıta bağlı, belirsizliği açıklayan ön değerlendirme önerir
  İnsanlar karşı nedenleri, itirazları ve olası hak ihlallerini doğrular
  Kanıt yetersizse bunu açıkça belirt; olumlu etki uydurma
  Kanıt yeterliyse boyut bazında gerekçeli sonuç ve sınırlılıkları kaydet
  Yetkili insanlardan düzeltme ve sonraki ölçüm kararı al
  Yalnızca anonim yayım incelemesinden sonra kamuya açıklama yap
```

**Temel ilke:** Algoritma insan yaşamındaki değişimi kanıtlarla incelemeyi destekler; uygun araştırma düzeni ve kanıt olmadan **kesin nedensel etki yüzdesi** veremez. Her önemli karar ve algoritma güncellemesi insan denetiminde kalır.
