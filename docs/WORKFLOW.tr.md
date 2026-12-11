# NextResult · Sonuç kanıtından güvenli bulguya

[English](WORKFLOW.md) · [Türkçe](WORKFLOW.tr.md) · [Modül sayfası](../README.tr.md)

Yerel pilot, izinli NextVoice öz bildirimli faydalılık değerlendirmelerini gösterir. Puan tek başına doğrulanmış insan etkisi değildir. Geniş değerlendirme ve yayımlama akışı öneridir.

![İş akışı ve durma koşulu](../assets/workflow.tr.svg)

## Algoritma

1. **Sonucu ve başlangıcı tanımla.** Etkilenen insanları, beklenen faydayı, başlangıcı ve olası zararı belirle. Bilinmeyen başlangıcı uydurma, eksik olarak kaydet.
2. **Yetkili kanıtı topla.** Yalnız gerekli yetkili girdileri kullan. Geri bildirimi, tamamlanan işi, karşılaştırmayı ve öz bildirimi ayır; gizli oyu kişisel geri bildirimle birleştirme.
3. **Etkileri ve zararları karşılaştır.** Uygun olduğu yerde karşılaştır; itirazı, olumsuz etkileri, eksik grupları ve belirsizliği görünür tut. Faaliyet sonuç kanıtı değildir.
4. **Bulguyu bağımsız incelet.** Üretilen analizi yetkili insan değerlendirmesinden ayır. Gerekçeli bulguyu, doğrulamayı ve izlemeyi kaydet.
5. **Korumalı kaydı açık özetten ayır.** Ayrıntılı vakayı koru. Yalnız açıklama riski kabul edilebilirse ve açık onay varsa asgari, incelenmiş özeti yayımla.

## Durma koşulları

Yeterli, incelenmiş kanıt olmadan iyileşme iddiası yok. Açıklama riski yüksekse daha genel güvenli özet kullan ya da yayımlama.

## Önerilen kabul kontrolleri

- Öz bildirimli puanlar doğrulanmış etki olarak etiketlenmemeli.
- Yetersiz kanıt ve olası zararlar yetkili inceleyene görünmeli.
- Açık özette kişisel veri bulunmamalı.

Bu dokümantasyon değişikliği yeni bir çalışma zamanı testi veya dağıtım kanıtı değildir.

## Kaynak ve kapsam

- İncelenen `main` commit’i: `d16c0631b0b710a95580e5d6f04c5c119a4a20c8`.
- [EVALUATION_ALGORITHM.md](../EVALUATION_ALGORITHM.md)
- [nextreport](https://github.com/human-centered-computing/nextreport)
