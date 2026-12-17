# Citizen user story’leri

## Vatandaş kaydı

Kayıt görevlisi olarak vatandaşın kimlik ve doğum bilgilerini kaydetmek istiyorum, böylece kaydı daha sonra sorgulayabilirim.

- Geçerli form ve kullanılmamış kimlikle kayıt tamamlanınca vatandaşın detay sayfası açılır. Ad, soyad ve doğum tarihi detayda görünür.
- Kimlik zaten kullanılmışsa, zorunlu bir alan eksikse veya doğum tarihi okunamıyorsa form yeniden gösterilir. Hata ve girilen değerler formda görünür.

## Vatandaş bilgilerini düzenleme

Kayıt görevlisi olarak mevcut vatandaşın bilgilerini formdan güncellemek istiyorum.

- Düzenleme sayfası mevcut bilgileri gösterir. Başarılı gönderimden sonra detay sayfası güncellenmiş bilgileri gösterir.
- Form gövdesine farklı bir kimlik eklense bile güncelleme URL'deki vatandaş kaydına uygulanır.

## Kayıtları bulma

Kayıt görevlisi olarak bir vatandaşı kimliğiyle sorgulamak veya kayıtları sayfalayarak incelemek istiyorum.

- Bilinen kimlikle sorgu 200, bulunmayan kimlikle sorgu 404 döner.
- Parametresiz liste isteği ilk sayfayı ve en fazla 10 kayıt döndürür.
- Yazmaya ara verildiğinde 200 ms sonra kimlik veya ad soyadla eşleşen kayıtların ilk sayfası görünür. İkinci sayfaya geçildiğinde aynı filtre uygulanır.
- Arama kutusu temizlendiğinde ilk sayfada tüm kayıtlar görünür. JavaScript kapalıyken Ara düğmesi aynı filtreyle tam sayfa döndürür.

## Durum ve silme

Kayıt görevlisi olarak bir kaydı askıya almak, yeniden aktifleştirmek veya silmek istiyorum.

- Askıya alma ve aktifleştirme sonrası detay sayfası sırasıyla `SUSPENDED` ve `ACTIVE` durumunu gösterir.
- Başarılı silme listeye yönlendirir. Silinen kaydın detay sayfası 404 döner.

## Dil seçimi

Kayıt görevlisi olarak ekranları tercih ettiğim dilde kullanmak istiyorum.

- Türkçe arayüzde `ACTIVE` durumu “Aktif”, İngilizce arayüzde “Active” olarak listede, detayda ve durum seçiminde görünür.
- Dil seçimi liste, detay ve form arasında gezinirken korunur.
- Geçersiz doğum tarihi gönderildiğinde hata özetindeki bağlantı doğum tarihi alanına odak verir. Alanın hata metni `aria-describedby` ile ilişkilidir.
