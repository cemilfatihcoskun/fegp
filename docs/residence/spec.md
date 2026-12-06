# Residence

Flyway V2 migration’ı PostgreSQL’de `residences` tablosunu oluşturur. JPA repository kayıtları `residence_id` birincil anahtarıyla saklar.

## HTTP sözleşmesi

| İşlem | Uç nokta | Sonuç |
| --- | --- | --- |
| Oluştur | `POST /api/residences` | 200 ve yeni kayıt, tekrarlanan anahtarda 422 |
| Listele | `GET /api/residences?page=0&limit=10` | 200 ve sayfalanmış kayıt dizisi |
| Sorgula | `GET /api/residences/{residenceId}` | 200 ve aktif kayıt, pasif kayıtta 422, kayıt yoksa 404 |
| Güncelle | `PUT /api/residences` | 200 ve güncel kayıt, kayıt yoksa 404 |
| Sil | `DELETE /api/residences/{residenceId}` | 200 ve silinen kayıt, kayıt yoksa 404 |

POST ve PUT gövdeleri ile kayıt cevapları `residenceId`, `city`, `district`, `neighborhood` ve `active` alanlarını kullanır. İstemci pozitif bir `residenceId` ve açık bir `active` değeri gönderir. Adres alanlarının her biri dolu ve en fazla 100 karakter olmalıdır. Geçersiz gövde 400 döner.

Liste, aktif ve pasif kayıtları anahtar sırasıyla döndürür. Sayfa numarası en az 0, sayfa boyutu en az 1 olarak uygulanır. PUT, gövdedeki anahtarı kullanarak adres alanlarının ve durumun tamamını günceller. Güncelleme ve silme pasif kayıtlara da uygulanabilir.
