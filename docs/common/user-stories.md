# Common user story’leri

## Tutarlı hata yanıtı

API istemcisi geliştiricisi olarak hataları ortak bir biçimde almak istiyorum, böylece istemci gerekçeyi ve düzeltilecek alanı gösterebilir.

- Okunabilen bir gövdede alan doğrulaması başarısız olduğunda cevap 400 ve ilgili alanı içeren bir `violations` listesi taşır.
- Bulunamayan kayıt ve iş kuralı ihlali sırasıyla 404 ve 422 döner. Her ikisi de istek yolunu ve zaman damgasını içerir.
