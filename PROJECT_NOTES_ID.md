# NusaBank Mobile - Catatan Penguatan Versi Presisi

Project ini sudah diperkuat menjadi simulasi mobile banking yang lebih presisi dan realistis untuk portfolio Android senior.

## Penguatan Utama

1. Branding NusaBank
   - Logo dipakai pada launcher icon, splash screen, login, dan app bar.
   - UI tetap clean, modern, minim separator garis, dan menggunakan rounded premium surface.

2. Clean Architecture dan MVVM
   - Presentation hanya memegang UI state dan event.
   - Domain memegang business rule, use case, policy validation, dan model bersih.
   - Data memegang Retrofit, DTO, mapper, Room, DataStore, dan repository implementation.

3. Transfer Flow Lebih Tepat
   - Details
   - Precision Review
   - Confirmation
   - PIN Authorization
   - Receipt

4. Transfer Policy Engine
   - Validasi rekening sumber.
   - Validasi rekening tujuan.
   - Minimal transfer Rp10.000.
   - Cek available balance.
   - Cek daily limit tersisa.
   - Estimasi biaya interbank.
   - Deteksi beneficiary baru.
   - Deteksi amount medium/high risk.
   - Deteksi schedule date untuk scheduled/recurring transfer.
   - Deteksi remark sensitif seperti crypto, urgent, loan, investment, pin, password.
   - Menghasilkan trust score, risk finding, authorization requirement, dan allow/block decision.

5. Security Flow
   - TokenManager berbasis DataStore.
   - AuthInterceptor menyisipkan Authorization, Device ID, App Version, Platform, Request ID, Client Time, dan Channel.
   - PIN tidak disimpan di local storage dan dihapus dari UI state setelah execution success.
   - Proguard/R8 aktif pada release build.

6. UI Enhancement
   - Dashboard command center.
   - Multi account carousel.
   - Financial intelligence cards.
   - Security center.
   - Smart banking service cards.
   - Transfer beneficiary cards.
   - Precision risk review card.
   - Policy metric cards.
   - Modern chip, gradient panel, soft cards, and premium app bar.

## Demo Login

Username: Yonatan  
Password: password123

## Catatan Build

Buka project di Android Studio, lakukan Sync Gradle, lalu Run. Environment saat ini tidak menjalankan full Android Gradle build, tetapi source code dan struktur project sudah disiapkan secara utuh.
