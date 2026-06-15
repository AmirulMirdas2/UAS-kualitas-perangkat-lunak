# 📱 UAS Kualitas Perangkat Lunak — Automation Test Mobile

> **Appium + Java + TestNG** untuk menguji aplikasi login **Flutter** pada emulator Android.

---

## 📋 Deskripsi

Project ini merupakan tugas UAS mata kuliah **Kualitas Perangkat Lunak** yang mengimplementasikan **Automation Testing** pada aplikasi mobile. Terdiri dari dua komponen utama:

1. **`tugas_login/`** — Aplikasi Flutter (login sederhana 2 halaman)
2. **`tugas-appium/`** — Project Maven untuk automation test menggunakan Appium

---

## 🏗️ Struktur Project

```
uas/
├── 📂 tugas_login/                                  ← Flutter Project
│   ├── lib/
│   │   └── main.dart                                ← Source code aplikasi (2 halaman)
│   └── build/app/outputs/flutter-apk/
│       └── app-debug.apk                            ← ⬇️ APK siap install
│
├── 📂 tugas-appium/                                 ← Maven Project (Automation Test)
│   ├── pom.xml                                      ← Dependencies & plugins
│   ├── testng.xml                                   ← Konfigurasi TestNG suite
│   ├── src/test/java/com/automation/
│   │   └── LoginTest.java                           ← 3 Test Cases
│   └── target/surefire-reports/                      ← 📊 Hasil test report
│       ├── emailable-report.html                    ← Report HTML (bisa dibuka di browser)
│       ├── index.html                               ← Report detail per test
│       ├── testng-results.xml                       ← Hasil dalam format XML
│       └── TestSuite.txt                            ← Ringkasan hasil test
│
├── script_presentasi.txt                            ← Script untuk video presentasi
├── .gitignore
└── README.md                                        ← File ini
```

---

## 📍 Lokasi File Penting

| File | Path | Keterangan |
|------|------|------------|
| **APK Debug** | `tugas_login/build/app/outputs/flutter-apk/app-debug.apk` | APK yang diinstall ke emulator (~158 MB) |
| **Test Report HTML** | `tugas-appium/target/surefire-reports/emailable-report.html` | Buka di browser untuk melihat hasil test |
| **Test Report Detail** | `tugas-appium/target/surefire-reports/index.html` | Report detail dengan navigasi per test case |
| **Test Results XML** | `tugas-appium/target/surefire-reports/testng-results.xml` | Hasil test dalam format XML |
| **Test Summary** | `tugas-appium/target/surefire-reports/TestSuite.txt` | Ringkasan singkat: `Tests run: 3, Failures: 0` |

---

## 📱 Aplikasi Flutter — `tugas_login`

Aplikasi login sederhana dengan **2 halaman**:

### Halaman 1: Login
- TextField **Email** — input alamat email
- TextField **Password** — input password (tersembunyi)
- Button **Login** — validasi kredensial
- Text **Error** — muncul jika login gagal

### Halaman 2: Beranda
- Icon ✅ centang hijau
- Text **"Login Berhasil!"**
- Button **Logout** — kembali ke halaman Login

### Kredensial Valid
```
Email    : user@test.com
Password : 123456
```

### Semantics Identifier
Setiap widget interaktif dibungkus `Semantics(identifier: ...)` agar Appium dapat menemukan elemen melalui atribut `resource-id` di Android:

| Widget | Identifier | Tipe di Android |
|--------|-----------|-----------------|
| TextField Email | `email_field` | `EditText` |
| TextField Password | `password_field` | `EditText` |
| Button Login | `login_button` | `View > Button` |
| Text Error | `error_text` | `View` |
| Text Berhasil | `success_text` | `View` |
| Button Logout | `logout_button` | `View > Button` |

---

## 🧪 Test Cases — `tugas-appium`

### Dependencies
| Library | Versi | Keterangan |
|---------|-------|------------|
| `io.appium:java-client` | 8.6.0 | Appium client (sudah include Selenium) |
| `org.testng:testng` | 7.9.0 | Testing framework |
| `maven-surefire-plugin` | 3.2.5 | Test runner |
| `maven-compiler-plugin` | 3.11.0 | Java 17 compiler |

### Daftar Test Case

| # | Test Case | Priority | Deskripsi | Depends On |
|---|-----------|----------|-----------|------------|
| TC01 | `testLoginBerhasil` | 1 | Login dengan email & password benar → assert "Login Berhasil!" muncul | - |
| TC02 | `testLogout` | 2 | Klik Logout → assert kembali ke halaman Login | TC01 |
| TC03 | `testLoginGagal` | 3 | Login dengan password salah → assert pesan error muncul | - |

### Hasil Test ✅
```
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 77.50 s
BUILD SUCCESS
```

---

## ⚙️ Prasyarat

Pastikan sudah terinstall di mesin Anda:

| Software | Versi | Cek dengan |
|----------|-------|------------|
| Java JDK | 17+ | `java -version` |
| Node.js | 18+ | `node -v` |
| Maven | 3.8+ | `mvn -version` |
| Flutter | 3.x | `flutter --version` |
| Android Studio | Latest | Emulator + ADB |
| Appium | 2.x | `appium -v` |
| UiAutomator2 Driver | Latest | `appium driver list --installed` |

---

## 🚀 Cara Menjalankan

### 1. Clone Repository
```bash
git clone <URL_REPOSITORY>
cd uas
```

### 2. Build APK Flutter (opsional — APK sudah tersedia di repo)
```bash
cd tugas_login
flutter pub get
flutter build apk --debug
```

### 3. Buka 3 Terminal Bersamaan

**Terminal 1 — Jalankan Emulator:**
```bash
emulator -avd Pixel_6 -gpu swiftshader_indirect -no-snapshot
```
> Tunggu sampai emulator menyala sempurna.

**Setelah emulator menyala, install APK:**
```bash
adb install tugas_login/build/app/outputs/flutter-apk/app-debug.apk
```

**Terminal 2 — Jalankan Appium Server:**
```bash
appium
```
> Tunggu sampai muncul: `Appium REST http interface listener started on 0.0.0.0:4723`

**Terminal 3 — Jalankan Test:**
```bash
cd tugas-appium
mvn clean test
```

### 4. Lihat Hasil Test
- **Di terminal:** Lihat output `Tests run: 3, Failures: 0`
- **Di browser:** Buka `tugas-appium/target/surefire-reports/emailable-report.html`

---

## 🔧 Arsitektur Testing

```
┌─────────────────┐     HTTP      ┌─────────────────┐    ADB     ┌──────────────┐
│   Test Script   │ ──────────▶  │  Appium Server  │ ────────▶ │   Emulator   │
│   (Java +       │   :4723      │  (Node.js)      │           │   (Android)  │
│    TestNG)      │              │                 │           │              │
│                 │  ◀──────────  │  UiAutomator2   │ ◀────────  │  Flutter App │
│   LoginTest.java│   Response   │    Driver       │  Result   │  tugas_login │
└─────────────────┘              └─────────────────┘           └──────────────┘
```

---

## 📝 Catatan Teknis

- **Semantics `identifier`** di Flutter menjadi **`resource-id`** di Android (bukan `content-desc`)
- Elemen dicari menggunakan **XPath**: `//*[@resource-id='email_field']`
- Untuk tombol (ElevatedButton), perlu mencari child `android.widget.Button` karena Semantics membuat wrapper View
- `autocorrect: false` dan `enableSuggestions: false` ditambahkan pada TextField agar `sendKeys` tidak dimodifikasi keyboard Android
- `hideKeyboard()` dipanggil antar input field agar keyboard tidak menghalangi elemen berikutnya

---

## 👤 Dibuat Oleh

| | |
|---|---|
| **Nama** | Ammirul Mirdas |
| **NIM** | 2308107010070 |
| **Mata Kuliah** | Kualitas Perangkat Lunak |
| **Tugas** | UAS — Automation Test Mobile |
