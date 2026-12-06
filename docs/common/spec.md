# Common

İş modülleri için ortak hata türlerini ve HTTP hata biçimini sağlar. `GlobalExceptionHandler`, hataları `ProblemDetail` yanıtlarına çevirir.

| Durum | HTTP | Problem türü |
| --- | --- | --- |
| Okunamayan istek gövdesi | 400 | `parsing-error` |
| Gövde alanı doğrulaması | 400 | `validation-error` |
| Kaynak bulunamadı | 404 | `resource-not-found-error` |
| İş kuralı ihlali | 422 | `business-rule-error` |
| Beklenmeyen hata | 500 | `unknown-error` |

Yanıtta problem türü, başlık, durum, açıklama, istek yolu ve `timestamp` bulunur. Alan doğrulama hatalarında `violations` listesi alan adı ve mesajı taşır.
