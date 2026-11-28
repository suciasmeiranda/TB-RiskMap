# 🫁 TB-RiskMap

**TB-RiskMap** adalah aplikasi Android berbasis Java untuk memetakan, menganalisis, dan memprediksi tingkat kerentanan serta risiko penyebaran **Tuberculosis (TB)** di 38 provinsi Indonesia menggunakan model **Machine Learning**.

---

## 📱 Tampilan Aplikasi (App Screenshots)

| Dashboard Beranda | Peta Risiko Interaktif | Peringkat & Statistik | Detail & Rekomendasi |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/home.png" width="220" alt="Home Dashboard"/> | <img src="docs/screenshots/map.png" width="220" alt="Peta Interaktif"/> | <img src="docs/screenshots/stats.png" width="220" alt="Statistik & Peringkat"/> | <img src="docs/screenshots/detail.png" width="220" alt="Detail & Rekomendasi"/> |

> *Catatan: Letakkan tangkapan layar (screenshot) aplikasi Anda di folder `docs/screenshots/` dengan nama `home.png`, `map.png`, `stats.png`, dan `detail.png`.*

---

## 🎯 Fungsi & Tujuan Aplikasi

Aplikasi **TB-RiskMap** dirancang sebagai sistem pendukung keputusan (*Decision Support System*) untuk membantu pemangku kepentingan (*stakeholders*), Kementerian Kesehatan, dinas kesehatan daerah, serta petugas medis dalam:

1. **Pemetaan Spasial Risiko TB (Spatial Risk Mapping)**
   - Memvisualisasikan distribusi risiko Tuberkulosis di seluruh wilayah Indonesia secara geografis dan interaktif.
   - Memudahkan pemantauan wilayah mana yang berada dalam kondisi aman (*Low Priority*) hingga darurat (*Critical Alert*).

2. **Prediksi Berbasis Machine Learning (AI-Powered Prediction)**
   - Menggunakan algoritma Machine Learning (Gradient Boosting Decision Tree Ensemble) untuk menganalisis keterkaitan antara 6 faktor utama (Faskes, Tenaga Medis, Sanitasi, Kepadatan Penduduk) dengan tingkat kerentanan TB.

3. **Optimalisasi Alokasi Sumber Daya Kesehatan (Targeted Resource Allocation)**
   - Membantu pemerintah dan pengambil kebijakan mengalokasikan anggaran, ketersediaan obat TB, alat tes PCR/TCM, serta distribusi dokter/perawat secara lebih tepat sasaran ke wilayah yang paling membutuhkan.

4. **Penyediaan Rekomendasi Intervensi Otomatis (Actionable Policy Recommendations)**
   - Menggenerasi saran aksi konkret secara otomatis berdasarkan analisis ketimpangan indikator di setiap provinsi.
   - Contoh rekomendasi: *Active Case Finding* (skrining masif) di area berpopulasi padat, penambahan nakes, atau perbaikan infrastruktur sanitasi.

5. **Transparansi & Intelijen Kesehatan Masyarakat (Public Health Intelligence)**
   - Menyediakan akses data indikator kesehatan terpadu dari 38 provinsi dalam bentuk visualisasi grafis yang intuitif dan mudah dipahami.

---

## 🌟 Fitur Utama

- 🏠 **Dashboard Beranda (Home)**
  - Menampilkan ringkasan tingkat risiko TB secara Nasional maupun per Provinsi.
  - Menampilkan data riil indikator kesehatan (Jumlah Rumah Sakit, Puskesmas, Dokter, Perawat, Akses Sanitasi, dan Kepadatan Penduduk).
  - Klasifikasi risiko otomatis berbasis Machine Learning (*Low Priority*, *Medium Priority*, dan *Critical Alert*).
  - Pemilih lokasi interaktif untuk melihat data provinsi mana saja secara instan.

- 🗺️ **Peta Risiko Interaktif (Map)**
  - Peta spasial Indonesia yang didukung **Leaflet.js** dan **OpenStreetMap** di dalam `WebView`.
  - Penanda (*markers*) warna-warni berdasarkan tingkat risiko (Hijau = Rendah, Orange = Sedang, Merah = Tinggi).
  - Integrasi dua arah antara JavaScript dan Android Java (`JavascriptInterface`) untuk membuka detail provinsi saat marker diklik.

- 📊 **Statistik & Peringkat (Stats)**
  - Grafik batang (*Bar Chart*) interaktif menampilkan Top 5 provinsi dengan skor risiko TB tertinggi.
  - Daftar lengkap 38 provinsi di Indonesia.
  - Fitur Pencarian (*Search*) nama provinsi secara real-time.
  - Filter cepat berbasis Chip (*All*, *High Risk*, *Medium Risk*, *Low Risk*).

- 🔍 **Detail Provinsi & Rekomendasi Otomatis (Detail & Recommendations)**
  - Rincian 6 indikator kesehatan & sosio-ekonomi per provinsi.
  - Bottom Sheet interaktif yang menjelaskan definisi dan dampak dari setiap indikator saat diklik.
  - **Sistem Rekomendasi Otomatis**: Memberikan panduan aksi prioritas bagi petugas kesehatan atau pemerintah daerah.

---

## 🚀 Cara Menjalankan & Menginstal Aplikasi

Aplikasi ini dapat dijalankan oleh orang lain menggunakan salah satu dari dua cara berikut:

### 📦 Cara 1: Menginstal Langsung File APK (Untuk Pengguna / Penguji)
Orang lain yang ingin mencoba aplikasi di HP Android mereka tanpa perlu membuka kode program dapat mengikuti langkah ini:

1. **Unduh File APK**:
   - Unduh file `app-debug.apk` dari rilis GitHub (*GitHub Releases*) atau tautan Google Drive yang disediakan.
2. **Izinkan Instalasi dari Sumber Tidak Dikenal**:
   - Buka **Pengaturan (Settings) HP > Keamanan (Security) > Izinkan Instalasi Aplikasi Luar / Unknown Sources**.
3. **Install & Jalankan**:
   - Buka file `.apk` yang telah diunduh, lalu tekan **Install**.
   - Aplikasi **TB-RiskMap** siap digunakan pada Android versi 7.0 (Nougat) ke atas.

---

### 💻 Cara 2: Menjalankan dari Source Code (Untuk Pengembang / Dosen / Penilai)
Bagi pengembang yang ingin membuka dan menjalankan source code menggunakan Android Studio:

1. **Prasyarat**:
   - Android Studio (Versi Gecko, Hedgehog, Ladybug, atau terbaru).
   - JDK 17 atau lebih baru.
   - Perangkat Android fisik dengan USB Debugging aktif ATAU Android Emulator (API 24+).

2. **Langkah-langkah**:
   - **Clone Repositori**:
     ```bash
     git clone https://github.com/USERNAME/TB-RiskMap.git
     ```
   - **Buka di Android Studio**:
     Buka Android Studio, pilih **File > Open**, lalu pilih folder `TB-RiskMap`.
   - **Gradle Sync**:
     Tunggu hingga Android Studio selesai melakukan Gradle Sync otomatis.
   - **Jalankan Aplikasi**:
     Pilih emulator atau HP fisik yang terhubung, lalu klik tombol **Run ▶️** (atau tekan `Shift + F10`).

---

## 🛠️ Spesifikasi & Teknologi

- **Bahasa Pemrograman**: Java (JDK 17)
- **Min SDK**: Android 7.0 (API Level 24) / Target SDK 35
- **Komponen UI**:
  - Material Design 3 (`MaterialCardView`, `MaterialButton`, `ChipGroup`, `BottomSheetDialog`)
  - BottomNavigationView & Fragment-based Architecture
  - RecyclerView & SearchView
- **Peta Interaktif**: Leaflet.js + OpenStreetMap via Android `WebView`
- **Machine Learning Model**: `TBRiskModel` (Embedded Decision Tree / Gradient Boosting Ensemble dalam kode Java murni tanpa dependensi eksternal yang berat)

---

## 📈 Indikator Dataset (2024 Dataset)

Model Machine Learning mengevaluasi 6 indikator utama per provinsi:
1. **Jumlah Rumah Sakit** (per 100.000 penduduk)
2. **Jumlah Puskesmas** (per 100.000 penduduk)
3. **Rasio Dokter** (Umum & Spesialis per 100.000 penduduk)
4. **Rasio Perawat** (per 100.000 penduduk)
5. **Persentase Akses Sanitasi Layak** (%)
6. **Kepadatan Penduduk** (jiwa/km²)

---

## 📂 Struktur Proyek

```
TB-RiskMap/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   └── indonesia_map.html        # Map Leaflet.js & HTML Script
│   │   │   ├── java/com/example/tb_riskmap/
│   │   │   │   ├── MainActivity.java         # Activity Utama & Navigasi BottomBar
│   │   │   │   ├── HomeFragment.java         # Dashboard Beranda
│   │   │   │   ├── MapFragment.java          # Fragment Peta Interaktif
│   │   │   │   ├── StatsFragment.java        # Fragment Statistik & Peringkat
│   │   │   │   ├── ProvinceDetailFragment.java# Fragment Detail Provinsi
│   │   │   │   ├── ProvinceAdapter.java      # Adapter RecyclerView Provinsi
│   │   │   │   ├── ProvinceData.java         # Model Data Provinsi
│   │   │   │   ├── ProvinceRepository.java   # Dataset 38 Provinsi Indonesia
│   │   │   │   └── TBRiskModel.java          # Inference Machine Learning
│   │   │   └── res/                          # Layout XML, Colors, Styles, Drawables
```

---

## 📄 Lisensi
Dikembangkan untuk analisis risiko Tuberculosis & pemetaan kesehatan wilayah Indonesia.
