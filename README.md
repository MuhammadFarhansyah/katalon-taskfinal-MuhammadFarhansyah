# Mobile Test Automation — Sauce Labs My Demo App (Android)

Repository ini berisi implementasi otomatisasi pengujian aplikasi mobile **Sauce Labs My Demo App** untuk platform Android menggunakan **Katalon Studio** dan **Appium**, lengkap dengan **Data-Driven Testing (DDT)** dan **Test Suite**.

## Video Demo Pengujian

* **Rekaman Eksekusi Pengujian:** [QA Final Exercise Mobile.mp4](https://drive.google.com/file/d/1CWpynwZCempu55OMcUIeeJKPCWmJAhEE/view?usp=sharing)

## Informasi Teknis

* **Aplikasi Target:** My Demo App (`com.saucelabs.mydemoapp.android`)
* **File APK:** `mda-2.2.0-25.apk` (Sumber: `saucelabs/my-demo-app-android`)
* **Framework & Tools:** Katalon Studio `10.4.3`, Appium (`UiAutomator2`), Groovy
* **Perangkat Uji:** Xiaomi `22081283G` (Android 14)

## Cakupan Skenario & Test Cases

| Kode | Nama Skenario | Deskripsi & Ekspektasi Utama |
| :--- | :--- | :--- |
| **TC-01** | End-to-End Checkout Flow | Memilih produk **Sauce Labs Backpack**, menambah kuantitas, masuk ke keranjang lalu *Proceed to Checkout*, login dengan akun valid (`bod@example.com` / `10203040`), mengisi data pengiriman & pembayaran (`Rebecca Winter`, kartu `3258125675687891`, exp `03/25`, CVV `123`), menyelesaikan pesanan (*Place Order*), dan kembali ke katalog. |
| **TC-02** | Validasi Formulir Login (DDT) | Menguji skenario login menggunakan data pada `TD_Login` (`empty_all`, `empty_pass`, `locked_user` dengan `alice@example.com`, serta `valid_login` dengan `bod@example.com` / `10203040`) dan memverifikasi hasil login. |
| **TC-03** | Web View URL Validation | Membuka menu **WebView** dari drawer samping, memasukkan URL tanpa `https://` lalu menekan tombol submit, serta memverifikasi pesan validasi/error pada layar. |

## Struktur Project

```text
├── Data Files/
│   └── TD_Login               # Data uji DDT (username, password, scenario)
├── Object Repository/
│   ├── Login/                 # Object halaman login & navigasi awal
│   └── WebView/               # Object menu drawer, input URL, dan tombol WebView
├── Reports/                   # Hasil eksekusi test case dan test suite
├── Test Cases/
│   ├── TC_02_ValidasiLogin    # Script login validation berbasis variabel DDT
│   └── TC_03_WebView          # Script pengujian fitur WebView
└── Test Suites/
    └── TS_Mobile_FinalProject # Test suite & konfigurasi Data Binding
