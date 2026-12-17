# Citizen
Vatandaş kaydı

## Nesne Yapısı
citizens
citizen_id VARCHAR(11) PRIMARY KEY,
first_name VARCHAR(32) NOT NULL,
last_name VARCHAR(16) NOT NULL,
status VARCHAR(16) NOT NULL,
birth_date TIMESTAMPTZ NOT NULL,
version BIGINT NOT NULL DEFAULT 0

## Kısıtlar
- citizen_id lar validateCitizenId ile teyit edilip TCKN 11 haneli checksum a göre değer alır.
- first_name, last_name blank olamaz.
- status yalnızca ACTIVE, SUSPENDED, DEAD CitizenStatus enumlarından biri olabilir.
- birth_date null, bugünden 150 yıl önce, bugünden sonra olamaz. 

## İş kuralları
- activate, suspend entity metodları ile vatandaş aktifleştirilip pasifleştirilebilir.

## Web kısmı

| İşlem | Uç nokta |
| --- | --- |
| Liste | `GET /citizens?page=0&limit=10` |
| Detay | `GET /citizens/{id}` |
| Yeni kayıt formu | `GET /citizens/new` |
| Kayıt oluşturma | `POST /citizens` |
| Düzenleme formu | `GET /citizens/{id}/edit` |
| Bilgileri güncelleme | `POST /citizens/{id}` |
| Askıya alma | `POST /citizens/{id}/suspend` |
| Aktifleştirme | `POST /citizens/{id}/activate` |
| Silme | `POST /citizens/{id}/delete` |

Thymeleaf, `CitizenForm` üzerinden form alanlarını bağlar. Doğum tarihi kayda UTC gün başlangıcı olarak aktarılır. Başarılı kayıt, güncelleme ve durum değişikliği detay sayfasına, silme işlemi listeye yönlendirir. Hatalı form tekrar gösterilir ve girilen alanlar korunur. Bulunamayan kayıtta HTML hata sayfası 404 ile döner.

Arayüz varsayılan olarak Türkçedir. Gezinme çubuğundan İngilizce seçilebilir ve tercih oturum boyunca korunur. Vatandaş durumları liste, detay ve formlarda seçili dilin etiketleriyle gösterilir.

Vatandaş formları alan hatasını girdinin yanında ve formun başındaki hata özetinde gösterir. Geçersiz gönderimden sonra odak özete taşınır.

Liste `q` parametresiyle kimlik numarası ve ad soyadda alt dize arar. Sonuçlar kimlik sırasındadır. `page` sıfır tabanlıdır, `limit` varsayılan 10 ve en fazla 50'dir. HTMX aramayı son değişiklikten 200 ms sonra ilk sayfada başlatır. Sonraki ve önceki sayfa bağlantıları terimi ve sayfa boyutunu taşır. Arama formu JavaScript kapalıyken GET ile gönderilebilir.

## Hatalar
CITIZEN_NOT_FOUND
CITIZEN_INVALID_CITIZEN_ID
CITIZEN_ALREADY_EXISTS
CITIZEN_INVALID_STATUS
CITIZEN_INACTIVE
CITIZEN_ACTIVE
CITIZEN_BLANK_FIRST_NAME
CITIZEN_BLANK_LAST_NAME
CITIZEN_EMPTY_BIRTHDAY
CITIZEN_TOO_OLD
CITIZEN_FUTURE_BIRTHDAY
