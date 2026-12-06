# Residence user story’leri

## Adres sorgulama

Adres bilgisine ihtiyaç duyan kullanıcı olarak kayıt numarasıyla aktif ikamet adresini görmek istiyorum.

- Repository’de aktif kayıt varsa sorgu 200 ile şehir, ilçe, mahalle ve `active: true` döner.
- Aynı anahtar için pasif kayıt varsa sorgu 422, kayıt yoksa 404 döner.

## Adres kaydı oluşturma ve listeleme

Kayıt görevlisi olarak ikamet adresini kaydetmek ve kayıtları sayfalayarak görmek istiyorum.

- Geçerli POST isteği 200 ve yeni kaydı döndürür. Aynı anahtarla sonraki POST 422 döner ve mevcut adresi korur.
- Eksik veya geçersiz gövde 400 döner. Liste aktif ve pasif kayıtları anahtar sırasıyla içerir.

## Adres güncelleme ve silme

Kayıt görevlisi olarak adres bilgilerini ve durumunu güncellemek, gerektiğinde kaydı silmek istiyorum.

- Mevcut anahtar ile PUT isteği güncellenmiş adresi döndürür. Pasif kayıt güncellenerek tekrar aktifleştirilebilir.
- Başarılı DELETE silinen kaydı döndürür. Silinen veya bulunmayan anahtar için tekil GET, PUT ve DELETE 404 döner.
