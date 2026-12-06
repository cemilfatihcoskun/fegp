# Yönetim paneli

React, TypeScript ve Vite ile çalışan geliştirme paneli, Citizen ve Residence modüllerine HTTP isteği gönderir. React Router her sayfaya ayrı bir adres verir. Kök adres `/admin` sayfasına yönlenir.

| Sayfa | Adres | İçerik |
| --- | --- | --- |
| Admin | `/admin` | Modül bağlantıları |
| Citizen | `/citizens` | Listele, kimlikle sorgula, oluştur, aktifleştir, askıya al, sil |
| Residence | `/residences` | Listele, numarayla sorgula, oluştur, güncelle, sil |

Citizen PUT mevcut kaydı güncelleme işlevi sunmadığı için panelde Citizen güncelleme işlemi bulunmaz. Residence PUT, kayıt numarasını JSON gövdesinden alır.

Panel gönderilecek HTTP metodunu ve yolu gösterir. Listeleme sayfa ve sayfa boyutu, tekil işlemler kayıt numarası, POST ve PUT ise düzenlenebilir JSON gövdesi alır. Yanıt alanı HTTP durum kodunu ve sunucu gövdesini gösterir. JSON gövdesi tarayıcıda doğrulanır ve girildiği biçimde gönderilir. Alan kuralları Spring API tarafından doğrulanır.

## Kurulum

Önce Spring backend’i geliştirme ortamında çalıştır. Ardından depo kökünden aşağıdaki komutları çalıştır.

```powershell
cd frontend
npm ci
npm run dev
```

Terminalde Vite’ın gösterdiği adresi aç. Vite, `/api` isteklerini varsayılan olarak `http://localhost:8080` adresindeki backend’e iletir. Farklı bir adres için `frontend/.env.example` içeriğini `frontend/.env.local` dosyasına kopyala ve `BACKEND_URL` değerini değiştir.

`npm run build` TypeScript denetimi ve paketleme yapar. `npm run preview` yerel önizlemeyi açar. Dağıtımda `/api` yolları backend’e yönlendirilir. `/admin`, `/citizens` ve `/residences` için sunucu `index.html` döndürür, böylece doğrudan açma ve sayfa yenileme çalışır. Bu panel mevcut API’nin yetkilendirme modelini kullanır. Panel geliştirme ortamında yerel kullanım için hazırlanmıştır.

## Dil desteği

i18next ve react-i18next, arayüz metinlerini `frontend/public/locales/tr.json` ve `en.json` dosyalarından HTTP ile yükler. Dil seçimi tarayıcıda saklanır. İlk açılışta desteklenen tarayıcı dili, yoksa Türkçe seçilir. Eksik çeviri anahtarları için İngilizce kullanılır. Protokol alanları, HTTP metotları ve backend tarafından dönen hata gövdeleri API sözleşmesindeki biçimleriyle gösterilir.

Sayfa bileşenleri `frontend/src/admin`, `frontend/src/citizen` ve `frontend/src/residence` altında bulunur. Her kaynak sayfası kendi API işlem listesini tanımlar. `frontend/src/shared` gezinmeyi, sayfa iskeletini ve istek ile yanıt bileşenlerini içerir. Yeni işlem eklerken ilgili modülde path, metot ve girdi tipini tanımla ve dil dosyalarını güncelle.

## Frontend testleri

`frontend` içinde ilk çalıştırmada Chromium’u kur ve testleri başlat.

```powershell
npm ci
npx playwright install chromium
npm test
```

Playwright Vite’ı otomatik başlatır ve API yanıtlarını tarayıcıda taklit eder. Testler gezinmeyi, istek yöntemlerini ve gövdelerini, HTTP hata gösterimini, JSON doğrulamasını ve dil tercihinin kalıcılığını kapsar. Bu testler için Spring veya PostgreSQL kurulumu gerekmez.
