# Yönetim paneli user story’leri

## Modüller arasında gezinme

Panel kullanıcısı olarak admin sayfasından Citizen veya Residence sayfasına gitmek ve bu sayfaları doğrudan adreslerinden açmak istiyorum.

- Kök adres admin sayfasına yönlendirir. Admin sayfasında Citizen ve Residence bağlantıları bulunur.
- `/citizens` ve `/residences` doğrudan açılabilir ve yenilemede aynı sayfada kalır. Tarayıcının geri düğmesi önceki sayfaya döner.

## API isteği gönderme

Geliştirici olarak bir kaynak, işlem ve girdi seçip Spring API’nin cevabını panelde görmek istiyorum.

- Citizen ve Residence sayfalarının her biri kendi işlemlerini gösterir.
- Listeleme isteği sayfa bilgilerini, tekil sorgu kayıt numarasını kullanır. Ekranda işleme ait HTTP metodu ve istek yolu görünür.
- Geçerli JSON nesnesi POST veya PUT isteğinin gövdesi olarak gönderilir. Geçersiz JSON’da form hata gösterir ve istek gönderilmez.
- Panel hem başarılı hem hatalı HTTP yanıtlarında durum kodunu ve sunucu gövdesini gösterir.

## Arayüz dilini seçme

Panel kullanıcısı olarak arayüzü Türkçe veya İngilizce kullanmak istiyorum.

- Dil seçildiğinde ilgili JSON sözlüğü kullanılır, arayüz metinleri güncellenir ve açılmış formun girdileri korunur.
- Sayfa yenilendiğinde son seçilen dil kullanılır.
