# FEGP çalışma kuralları

- Modül bazlı paket yapısı kullan. Neredeyse her zaman modüller birbirlerine citizenId ile bağlanır.
- Exception lar DomainException ve SystemException olarak ikiye ayrılır. Her hata sınıfı bunlardan birini döndürür. 
- Entity kesinlikle bağımsızdır. Anemik sınıflar oluşturma eğer mantık entity üzerinde uygulanıyorsa doğrudan entity sınıfı içinde yaz. Servis vs. diğer katmanlara karışma. Exception throw edebilir.
Invariant kullanılacak. Constructor private. Dış sınıflar create ile bu sınıfı üretilecek. Her field ın getter ı olabilir. Setter ı asla olmaz. Field lar business logic olarak sınıfın public metodundan değiştirilebilir.
- Repository katmanı yalnızca veritabanı bağlantısını kurar.
- Servis katmanı entity de doğrudan uygulanamayacak mantıkları sağlar. Exception throw edebilir.
- Web katmanı servis katmanını çalıştır. Kendisi entity ve repository ile doğrudan bir ilişki kurmaz.
- Web response ve request leri entity değil dto leri kullanır.
- Her modülün kendine has hata yönetimi var string enumu ve BusinessRuleException döndürecek şekilde static class lar la doludur.
- Modül davranışı değiştiğinde `docs/<modül>/spec.md` ve `user-stories.md` dosyalarını güncelle. Hikayelere doğrulanabilir kabul kriterleri ekle.
- Citizen modülü örnek modüldür. Diğer modülleri de aynı formatta tasarla.