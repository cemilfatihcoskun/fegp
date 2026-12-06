# FEGP çalışma kuralları

- Modül bazlı paket yapısını koru. Her iş modülünde `domain`, `application`, `infrastructure` ve `web` paketlerini ihtiyaca göre kullan.
- `domain` iş kurallarını, durum değişimlerini, domain hatalarını ve repository arayüzlerini içerir. Spring, JPA ve HTTP bağımlılıklarını dış katmanlarda tut.
- `application` kullanım senaryosunu yürütür. Repository arayüzlerinden veriyi alır, domain davranışını çağırır ve sonucu kaydeder. Uygulama servisine web DTO’su veya somut repository taşıma.
- `infrastructure` repository arayüzlerini uygular ve kalıcılık eşlemelerini yapar. `web` HTTP doğrulamasını, DTO eşlemelerini ve cevapları yönetir. Hataları mevcut `GlobalExceptionHandler` üzerinden eşle.
- Mevcut Java stilini izle. Açık İngilizce isimler, constructor injection, `private final` bağımlılıklar, web DTO’larında `record` ve erken hata kontrolleri kullan.
- Modül davranışı değiştiğinde `docs/<modül>/spec.md` ve `user-stories.md` dosyalarını güncelle. Hikâyelere doğrulanabilir kabul kriterleri ekle.
