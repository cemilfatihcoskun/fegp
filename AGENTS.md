# FEGP çalışma kuralları

- Modül bazlı paket yapısı kullan. Neredeyse her zaman modüller birbirlerine citizenId ile bağlanır.
- Entity kesinlikle bağımsızdır. Anemik sınıflar oluşturma eğer mantık entity üzerinde uygulanıyorsa doğrudan entity sınıfı içinde yaz. Servis vs. diğer katmanlara karışma. Exception throw edebilir.
- Repository katmanı yalnızca veritabanı bağlantısını kurar.
- Servis katmanı entity de doğrudan uygulanamayacak mantıkları sağlar. Exception throw edebilir. 
- Web katmanı servis katmanını çalıştır. Kendisi entity ve repository ile doğrudan bir ilişki kurmaz.
- Web response ve request leri entity değil dto leri kullanır.
- Business ve System olmak üzere 2 hata var Global hata yönetimi çoğunlukla bunları kullanır.
- Her modülün kendine has hata yönetimi var string enumu ve BusinessRuleException döndürecek şekilde static class lar la doludur.
- Modül davranışı değiştiğinde `docs/<modül>/spec.md` ve `user-stories.md` dosyalarını güncelle. Hikayelere doğrulanabilir kabul kriterleri ekle.
