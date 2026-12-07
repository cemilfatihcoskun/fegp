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
GET /api/citizens?page=0&limit=10
GET /api/citizens/{citizenId}
POST /api/citizens
PUT /api/citizens
DELETE /api/citizens/{citizenId}
GET /api/citizens/activate/{citizenId}
GET /api/citizens/suspend/{citizenId}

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
