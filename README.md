# NusaBank Mobile

NusaBank Mobile adalah project Android Kotlin dengan konsep mobile banking modern. Project ini dirancang sebagai portfolio senior-level Android dengan Clean Architecture, MVVM, Retrofit, Hilt, Room, DataStore, Coroutines, Flow, Jetpack Compose, dan Proguard/R8.

## Demo Account

Username: `Yonatan`  
Password: `password123`

## Tech Stack

- Kotlin
- Jetpack Compose
- MVVM
- Clean Architecture
- Retrofit
- OkHttp
- Hilt
- Room
- DataStore
- Coroutines
- Flow
- Proguard/R8

## Architecture

```txt
presentation
  screen, component, ui state, viewmodel

domain
  model, repository contract, usecase, transfer policy engine

data
  retrofit api, dto, mapper, repository implementation, room, datastore

core
  network, security, common, di
```

## Main Features

- Login with secure session storage
- NusaBank branded splash screen and app bar
- Dashboard account summary
- Balance visibility toggle
- Multi-account carousel
- Recent transaction history
- Financial intelligence widgets
- Security center
- Smart banking service cards
- Transfer to beneficiary or manual receiver
- Realtime, scheduled, and recurring transfer mode
- Transfer inquiry
- Precision risk review
- Daily limit validation
- Available balance validation
- Interbank fee estimation
- Beneficiary trust detection
- Sensitive remark detection
- Confirmation screen
- PIN authorization
- Receipt screen
- Offline-ready local cache with Room
- Mock fallback when backend is unavailable

## Stronger Transfer Flow

```txt
Transfer Details
  receiver, amount, remark, transfer mode

Precision Policy Review
  daily limit, available balance, fee, trust score, risk findings

Confirmation
  receiver, fee, total debit, authorization policy

PIN Authorization
  six digit PIN, never stored locally

Receipt
  secure transaction result
```

## Security Notes

- Access token and refresh token are stored through `TokenManager` using DataStore.
- API headers are centralized in `AuthInterceptor`.
- Request header includes Device ID, App Version, Platform, Request ID, Client Time, and Channel.
- PIN is only held temporarily in memory and cleared after successful execution.
- Release build uses R8/Proguard.

## How To Run

1. Extract the zip.
2. Open the `NusaBankMobile` folder in Android Studio.
3. Sync Gradle.
4. Run on emulator or Android device.
5. Login with the demo account above.

## Interview Explanation

This app uses Clean Architecture with clear separation between presentation, domain, and data layers. ViewModels expose immutable StateFlow UI state, UseCases own business validation, Repositories abstract data sources, and Retrofit/Room/DataStore are isolated inside the data layer. The transfer module includes a policy engine that evaluates daily limits, available balance, beneficiary trust, interbank fee, transfer mode, and suspicious remark patterns before inquiry and PIN authorization.

---

# Fullstack Integration Notes

Versi ini sudah disiapkan untuk terhubung langsung ke `NusaBankBackend`.

Debug `BASE_URL`:

```kotlin
http://10.0.2.2:8080/
```

Jalankan backend terlebih dahulu:

```bash
cd ../backend
go run ./cmd/api
```

Login demo:

```txt
username: Yonatan
password: password123
pin: 123456
```

Endpoint yang dipakai Android:

```txt
POST /v1/auth/login
POST /v1/auth/logout
GET  /v1/accounts
GET  /v1/accounts/{accountNumber}/transactions
GET  /v1/beneficiaries
GET  /v1/limits/daily
POST /v1/transfers/inquiry
POST /v1/transfers/execute
```

Mock fallback pada versi integrasi ini default `false`, sehingga kalau backend mati Android akan menampilkan error real. Ini sengaja dibuat agar proses debugging integrasi lebih tepat.


## Optimasi Integrasi Terbaru

- Transfer execute memakai `idempotency_key` yang dikirim ke backend Golang.
- DTO `TransferExecuteRequestDto` dan `TransferReceiptDto` sudah mengikuti kontrak backend terbaru.
- `TransferApiService` sudah memiliki endpoint `POST /v1/transfers/validate` untuk validasi policy dari server.
- Flow Android tetap mempertahankan Clean Architecture dan MVVM: UI -> ViewModel -> UseCase -> Repository -> Retrofit.
- Backend menyediakan insight dan audit endpoint untuk pengembangan dashboard/security screen berikutnya.

Endpoint tambahan yang sudah disiapkan backend:

```txt
GET  /v1/insights/summary
GET  /v1/audit/events
POST /v1/transfers/validate
POST /v1/transfers/execute dengan idempotency_key
```

## Feature Expanded Dashboard Integration

Versi ini menambahkan integrasi dashboard FE terhadap endpoint backend tambahan:

```txt
GET /v1/profile
GET /v1/cards
GET /v1/notifications
GET /v1/transfers/scheduled
GET /v1/insights/spending
GET /v1/security/checklist
```

Layer Android yang diperkuat:

- `AccountApiService` memiliki kontrak Retrofit untuk endpoint baru.
- DTO baru ada di `data/remote/dto/account`.
- Domain model baru ada di `domain/model/account/BankingExtraModels.kt`.
- Mapper DTO ke domain ditambahkan di `data/mapper/Mappers.kt`.
- `AccountRepository` dan `AccountRepositoryImpl` diperluas tanpa membocorkan DTO ke presentation layer.
- UseCase baru ditambahkan untuk profile, cards, notifications, scheduled transfers, spending radar, security checklist, insight summary, dan audit events.
- `DashboardViewModel` memuat data dashboard secara modular dan tetap expose immutable `StateFlow<DashboardUiState>`.
- `DashboardScreen` menampilkan section modern baru: Cards Command, Spending Radar, Scheduled Transfers, dan Smart Notifications.
