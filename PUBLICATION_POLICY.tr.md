# NextResult — Gizliliği Koruyan Anonim Sonuç Yayınlama Politikası (Taslak)

[English](PUBLICATION_POLICY.md) · [Türkçe](PUBLICATION_POLICY.tr.md) · [Deutsch](PUBLICATION_POLICY.de.md)

**Durum:** Tasarım ve politika önerisi. Henüz çalışan anonimleştirme, yayımlama veya veri işleme altyapısı yoktur. [NextResult](README.tr.md) · [Makale araştırma tasarımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/research-design.md)

## Amaç

NextVoice ile bildirilen sorunların, NextTask görevlerinin, NextProject dönüşüm projelerinin ve NextVote üzerinden yürütülen yetkili katılım süreçlerinin **insanlar üzerindeki doğrulanmış, yayımlanması hukuken mümkün ve güvenli sonuçlarını** kamuya sunabilmek. **Şikâyet eden, oy kullanan, zarar gören veya değerlendirmeye katılan kişiler kamuya açık sonuçlardan belirlenememelidir.**

## Ayrı tutulması gereken veri alanları

1. **Korunan değerlendirme alanı:** Ham geri bildirim, kişi ve iletişim bilgileri, hassas içerikler, vaka kimlikleri, ayrıntılı olaylar, kanıtlar, hukuki dayanak ve yetkiler, itirazlar ve gizli oy kayıtları. Yalnızca yetkili kişiler, asgari veri, uygun güvenlik ve kayıt saklama kuralları ile erişir.
2. **Kamuya açık sonuç alanı:** Özel kayıtlardan bağımsız yayın kimliği, mümkünse toplulaştırılmış göstergeler, ölçüm yöntemi, değerlendirme dönemi, sınırlılıklar, güvenli açıklamalar, onay ve düzeltme sürümleri. **Ham başvuru, bireysel oy, adres, kişiyle ilişkilendirilebilir kayıt bağlantısı ve kişiyi açığa çıkaran serbest metin yayımlanmaz.**

## Yayın öncesi zorunlu denetimler

1. **Amaç ve hukuki yetki:** Veri sorumlusu, kişisel veri işleme şartları, kamuya açıklama yetkisi, ölçülülük, saklama, bilgilendirme ve gerekli onaylar belirlenir. Rıza, tek başına bütün gizlilik risklerini ortadan kaldırmaz.
2. **Yeniden tanımlama risk analizi:** Küçük gruplar, nadir olaylar, kesin konum/tarih, diğer veri kaynaklarıyla eşleştirme, sonuçlardan tahmin yürütme ve farklı yayın sürümlerini karşılaştırarak kimlik çıkarma tehlikeleri incelenir.
3. **Veri koruma:** Riskli kategoriler birleştirilir, konum ve zaman genelleştirilir, küçük/hassas hücreler bastırılır, gerekli durumlarda uygun gizlilik teknikleri kullanılır. **İsim silmek, kimliği kodlamak veya veri üzerinde hash kullanmak tek başına anonimleştirme değildir.** Her koşul için güvenli sabit bir asgari grup sayısı yoktur.
4. **İnsan incelemesi:** Gizlilik, hukuk/insan hakları ve konu uzmanları ile ilgili yetkili birimler hem doğruluğu hem açıklama riskini inceler. Azınlık zararları ortalama puanlara gizlenmez.
5. **Yetkili yayın onayı:** Yayımlanacak veri kümesi ve anlatım, sorumlu kişi, tarih, sürüm, belirsizlik ve erişim kapsamı belgelenir.
6. **İtiraz, düzeltme ve geri çekme:** Hatalı veya riskli raporlar için başvuru yolu bulunur. Çevrimiçi içerik düzeltilip geri çekilse bile indirilmiş kopyaların kalabileceği açıkça değerlendirilir.

**Güvenlik kararı:** Yeterince güvenli ve hukuka uygun anonim çıktı üretilemiyorsa vaka düzeyinde sonuç yayımlanmaz. Yalnızca daha geniş anonim/toplulaştırılmış sonuç veya **hiç yayın yapılmaması** seçilir.

## Kamuya açık sonuç kaydı için örnek alanlar

| Alan | Kapsam | Sınır |
| --- | --- | --- |
| Kamu rapor kimliği | Korunan dosya kimliğinden bağımsız `NR-PUB-...` | İç vaka kimliği paylaşılmaz |
| Sorun türü | Genelleştirilmiş hizmet/altyapı kategorisi | Nadir olay ve kesin adres yok |
| Dönem | Geniş zaman aralığı | Kimliği açığa çıkaran kesin tarih yok |
| Yapılan işlem | Bilgilendirme, görev, dönüşüm türü | Kimlik ve gizli ayrıntılar yok |
| İnsani sonuç | Kanıta dayalı, güvenli toplulaştırılmış iyileşme/zarar | Kanıt yetersizse açıkça belirtilir |
| Haklar ve adalet | Güvenli biçimde sunulan inceleme bulguları | Kişisel veya özel nitelikli bilgi yok |
| Yöntem ve sınırlılıklar | Gösterge tanımı, örnekleme, belirsizlik | Ham hassas veri paylaşılmaz |
| Onay/sürüm | İnsan değerlendirmesi, tarih ve düzeltmeler | Yetki ve denetim korunur |

**NextVote özel kuralı:** Oy gizliliği gereken hallerde hiçbir sonuç bireyin oy tercihinin çıkarılmasına yol açmamalıdır. Özellikle küçük gruplarda oy dağılımı bile yayımlanamayabilir. Danışma sonuçları bağlayıcı seçim gibi sunulmaz.

**Akademik ilke:** Anonim rapor da metodolojik olarak yanlış olabilir; kamuya açıklanması bilimsel doğruluğun veya nedenselliğin ispatı değildir. KVKK ve diğer uygulanabilir hukuk açısından somut uygulama öncesi inceleme gereklidir.
