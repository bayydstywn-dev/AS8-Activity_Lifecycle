# AS8-Activity_Lifecycle

📱 **Android App Demo – Activity Lifecycle**

Repositori ini berisi contoh sederhana implementasi **Android Activity Lifecycle** menggunakan Java (Android Studio).  
Project ini dibuat untuk memenuhi tugas atau belajar bagaimana *lifecycle callbacks* bekerja.

---

## 🧠 Tentang Activity Lifecycle

Dalam Android, sebuah `Activity` melewati serangkaian *lifecycle states* saat aplikasi dijalankan, ditutup, atau di-pause. Callbacks utama yang biasa digunakan adalah:

- `onCreate()`  
- `onStart()`  
- `onResume()`  
- `onPause()`  
- `onStop()`  
- `onDestroy()`  

Lifecycle memungkinkan kita untuk menangani resource dan status UI di setiap fase aplikasi berjalan atau berhenti. :contentReference[oaicite:0]{index=0}

---

## 📌 Fitur dalam Project Ini

✔ Menampilkan contoh override lifecycle callbacks  
✔ Menampilkan log / Toast / tampilan ketika metode lifecycle dipanggil  
✔ Cocok untuk memahami urutan pemanggilan metode saat Activity lifecycle berubah  
✔ Dasar belajar yang bisa dikembangkan lebih jauh

---

## 📁 Struktur Project
AS8-Activity_Lifecycle/
├── app/
│ ├── src/main/java/.../MainActivity.java
│ ├── src/main/res/layout/activity_main.xml
│ └── AndroidManifest.xml
├── build.gradle
├── settings.gradle.kts
└── ...

---

## 🚀 Cara Build & Run

1. **Clone repo ini**
   ```bash
   git clone https://github.com/bayydstywn-dev/AS8-Activity_Lifecycle.git
2. Buka dengan Android Studio
    File → Open → pilih folder project
3. Sync Gradle & Build
    Pastikan build.gradle sudah sesuai dengan Android SDK yang kamu pakai
4. Run aplikasi di emulator / perangkat Android

📌 Contoh Log Lifecycle

Contoh log yang bisa kamu lihat saat jalankan aplikasi:

MainActivity: onCreate()
MainActivity: onStart()
MainActivity: onResume()
onPause() dipanggil saat keluar aplikasi / rotate

Ini akan membantu kamu paham kapan dan bagaimana tiap callback dipanggil secara berurutan.

📘 Referensi

Dokumentasi resmi Activity Lifecycle di Android Developer:
https://developer.android.com/guide/components/activities/activity-lifecycle

🧩 Pengembangan Selanjutnya

✔ Tambahkan lebih dari 1 Activity
✔ Logging ke file atau UI
✔ Demo perubahan konfigurasi (mis. rotate layar)
✔ Simulasi state save/restore
