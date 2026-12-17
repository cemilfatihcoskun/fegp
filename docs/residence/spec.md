# Residence

V2, `buildings` tablosunu oluşturur. `Building`, en fazla 10 karakterlik bina kimliğini birincil anahtar olarak kullanır. Kategori, şehir, ilçe, mahalle, sokak, dış kapı numarası, enlem ve boylam zorunludur. Bina adı isteğe bağlıdır. Kategori `RESIDENCE`, `WORKPLACE`, `PUBLIC` veya `OTHER` olarak metin biçiminde saklanır.

V3, `citizen_residences` tablosunu oluşturur. `CitizenResidence` kimliğini `citizen_residence_seq` dizisinden 50'lik gruplar halinde alır. Vatandaş, bina ve inceleyen görevli kimliklerini metin olarak tutar. PostgreSQL, bu kimliklerin varlığını yabancı anahtarlarla denetler.

İkamet durumu ve oluşturulma zamanı zorunludur. İç kapı numarası, ret gerekçesi ve inceleme zamanı isteğe bağlıdır. Durum metin olarak, zamanlar PostgreSQL'de `TIMESTAMPTZ` olarak saklanır.

## Bina ekranları

| İşlem | Uç nokta |
| --- | --- |
| Liste | `GET /buildings?page=0&limit=10` |
| Detay | `GET /buildings/{id}` |
| Yeni kayıt formu | `GET /buildings/new` |
| Kayıt oluşturma | `POST /buildings` |
| Düzenleme formu | `GET /buildings/{id}/edit` |
| Güncelleme | `POST /buildings/{id}` |
| Silme | `POST /buildings/{id}/delete` |

Thymeleaf formları `BuildingForm` ile bağlanır. Kayıt ve güncelleme detay sayfasına, silme listeye yönlendirir. Binaya bağlı ikamet kaydı varsa detay sayfasında silme hatası gösterilir. Gezinme, form etiketleri, kategoriler ve geri bildirimler Türkçe ve İngilizce gösterilir. Dil seçimi oturumda saklanır.

Bina formunda zorunlu ve hatalı alanlar etiketleriyle birlikte gösterilir. Hata özeti, her alan hatasını ilgili girdiye bağlar.

Bina listesinde `q`, bina numarası, adı, şehir, ilçe, mahalle, sokak ve dış kapı numarasında alt dize arar. Sonuçlar kimlik sırasındadır. Varsayılan sayfa boyutu 10, en büyük sayfa boyutu 50'dir. HTMX yazma durduktan 200 ms sonra ilk sayfayı getirir. Filtre ve sayfa boyutu sayfalama bağlantılarıyla taşınır. JavaScript olmadan arama GET formuyla çalışır.
