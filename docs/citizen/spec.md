# Citizen

Vatandaş kaydının kimlik bilgisini, adını, soyadını, doğum anını ve durumunu yönetir.

## İş kuralları

- `Citizen`, 11 haneli kimlik numarasının kontrol basamaklarını ve ad ile soyadın dolu olmasını doğrular. Durum değerleri `ACTIVE`, `SUSPENDED` ve `DEAD` olabilir.
- Kayıt sırasında `CitizenService` kimliğin kayıtlı olup olmadığını repository üzerinden sorgular. Domain mevcut kimliği reddeder. PostgreSQL tablosunun birincil anahtarı `citizen_id` alanıdır.
- Askıya alma ve aktifleştirme sırasıyla `SUSPENDED` ve `ACTIVE` durumunu atar. Mevcut uygulama kaynak duruma göre geçiş kısıtlaması uygulamaz.
- HTTP isteğinde `birthDate` zorunlu bir `Instant` alanıdır. Kalıcı kayıt PostgreSQL ve JPA üzerinden tutulur.

## HTTP sözleşmesi

| İşlem | Uç nokta | Sonuç |
| --- | --- | --- |
| Kaydet | `POST /api/citizens` | 200 ve oluşturulan kayıt |
| Listele | `GET /api/citizens?page=0&limit=10` | 200 ve vatandaş dizisi |
| Sorgula | `GET /api/citizens/{citizenId}` | 200 ve kayıt, bulunamazsa 404 |
| Sil | `DELETE /api/citizens/{citizenId}` | 200 ve silinen kayıt, bulunamazsa 404 |
| Askıya al | `GET /api/citizens/suspend/{citizenId}` | 200 ve güncel kayıt, bulunamazsa 404 |
| Aktifleştir | `GET /api/citizens/activate/{citizenId}` | 200 ve güncel kayıt, bulunamazsa 404 |
| Mevcut PUT davranışı | `PUT /api/citizens` | POST ile aynı kayıt akışı |

Kayıt gövdesi ve tekil kayıt cevabı `citizenId`, `firstName`, `lastName`, `birthDate` ve `status` alanlarını kullanır. Liste cevabı ayrıca `active` alanını içerir. JPA adaptörü `page` değerini en az 0, `limit` değerini en az 1 olarak uygular. Geçersiz gövde 400, geçersiz kimlik kontrol basamakları ve önceden kayıtlı kimlik 422 döner.

PUT üzerinden mevcut kaydın güncellenmesi için ürün davranışı henüz tanımlanmadı.
