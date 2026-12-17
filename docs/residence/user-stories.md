# Residence kullanıcı hikâyeleri

## Bina kaydı

Kayıt görevlisi olarak binayı adres ve koordinat bilgileriyle kaydetmek istiyorum.

- Geçerli kayıtta bina kimliği, kategori, adres bileşenleri ve koordinatlar `buildings` tablosundan geri okunabilir. Bina adı boş bırakılabilir.
- Zorunlu bir metin alanı boşsa veya sütun uzunluğunu aşıyorsa entity bir iş kuralı hatası döndürür.

## Bina yönetimi

Kayıt görevlisi olarak bina kayıtlarını listelemek, incelemek, güncellemek ve gerektiğinde silmek istiyorum.

- Geçerli form gönderilince detay sayfasında kategori, adres ve koordinatlar görünür. Aynı bina numarasıyla tekrar kayıt mevcut binayı değiştirmez ve formda hata gösterir.
- Düzenleme formu mevcut alanları gösterir. Gövdede başka bir bina numarası gönderilse bile güncelleme URL'deki kayda uygulanır.
- Bağlı ikamet kaydı olmayan bina silinince listeye dönülür ve sonraki detay sorgusu 404 verir. Bağlı ikamet kaydı olan bina için detay sayfasında hata görünür.
- İngilizce seçildiğinde liste, form ve detay ekranlarındaki başlıklar ve kategori adları İngilizce görünür. Dil seçimi sonraki sayfalarda korunur.
- Eksik şehirle gönderilen formda odak hata özetine gelir. Şehir hatasının bağlantısı etkinleştirildiğinde odak şehir alanına geçer.
- Şehir veya bina adı yazıldığında 200 ms sonra yalnızca eşleşen binalar görünür. İkinci sayfaya geçildiğinde filtre ve sayfa boyutu korunur.
- Eşleşme yoksa sonuç bulunamadığı bildirilir. Arama temizlenince liste ilk sayfadan başlar.

## İkamet kaydı

Kayıt görevlisi olarak bir vatandaşın ikametini bina ve inceleyen görevli kimlikleriyle kaydetmek istiyorum.

- Kayıt eklendiğinde kimlik `citizen_residence_seq` dizisinden üretilir. Vatandaş, bina ve görevli kimlikleri, durum ve oluşturulma zamanı kayıttan geri okunabilir.
- Görevli kimliği eksikse entity bir iş kuralı hatası döndürür. Verilen vatandaş, bina veya görevli kimliği ilgili tabloda yoksa PostgreSQL eklemeyi reddeder.
- İç kapı numarası, ret gerekçesi ve inceleme zamanı boş olarak kaydedilebilir.
