# Citizen user story’leri

## Vatandaş kaydı

Kayıt görevlisi olarak vatandaşın kimlik ve doğum bilgilerini kaydetmek istiyorum, böylece kaydı daha sonra sorgulayabilirim.

- Geçerli gövde ve kullanılmamış kimlik ile POST isteği 200 döner. Kimlik ile sorgulandığında doğum tarihi dahil aynı bilgiler alınır.
- Aynı kimlikle art arda yapılan ikinci kayıt isteği 422 döner. Zorunlu bir alan eksikse 400 döner.

## Kayıtları bulma

Kayıt görevlisi olarak bir vatandaşı kimliğiyle sorgulamak veya kayıtları sayfalayarak incelemek istiyorum.

- Bilinen kimlikle sorgu 200, bulunmayan kimlikle sorgu 404 döner.
- Parametresiz liste isteği ilk sayfayı ve en fazla 10 kayıt döndürür.

## Durum ve silme

Kayıt görevlisi olarak bir kaydı askıya almak, yeniden aktifleştirmek veya silmek istiyorum.

- Askıya alma cevabında durum `SUSPENDED`, aktifleştirme cevabında `ACTIVE` olur.
- Başarılı silme isteği silinen kaydı döndürür. Sonraki sorgu 404 döner.
