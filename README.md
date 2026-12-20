# Praktikum PBOL — Pertemuan Penambahan Nilai

- **Nama** : Rodotua Naomi Mutiara Simamora
- **NIM**  : 251402030

Repository ini berisi tiga program Java untuk tugas penambahan nilai Praktikum Pemrograman Berorientasi Objek Lanjutan (PBOL). Setiap baris kode sudah dilengkapi komentar singkat yang menjelaskan logikanya.

## Daftar Program

### 1. `Soal1RNM.java` — Kasir Warung Kopi Bu Sari
Program kasir sederhana dengan pendekatan OOP untuk menghitung total belanja kopi dan teh.
- Menampilkan daftar menu, harga, dan info promo diskon sebelum input.
- Validasi input memakai `Scanner` agar program tidak error saat dimasukkan huruf atau angka negatif.
- Diskon otomatis 10% untuk total belanja minimal `Rp50.000`.
- Format nominal sudah menggunakan pemisah ribuan Rupiah (`Rp52.000`).

### 2. `Soal2RNM.java` — Evaluasi Nilai Kuis Andi
Program untuk mengolah 5 nilai kuis (`70, 85, 90, 60, 75`) yang disimpan dalam array.
- Menggunakan `for-each` loop serta `Math.max` dan `Math.min` untuk mencari total, nilai tertinggi, dan nilai terendah.
- Menghitung rata-rata dan menentukan status kelulusan (`Lulus` jika minimal `70`, selain itu `Remedial`).
- Dilengkapi tampilan daftar nilai dan predikat huruf (`A`–`E`).

### 3. `Soal3RNM.java` — Parkir Kampus Pak Joko
Program penghitung biaya parkir motor menggunakan method `hitungBiaya(int jam)`.
- Tarif jam pertama `Rp3.000`, jam berikutnya `Rp2.000`, dengan batas maksimal `Rp15.000` per hari.
- Memanggil `hitungBiaya` secara berulang lewat loop untuk 3 motor (`1 jam`, `4 jam`, dan `10 jam`) lalu menghitung total pendapatannya.
- Dilengkapi ringkasan tarif di awal dan format Rupiah yang rapi.

## Cara Menjalankan

```bash
javac Soal1RNM.java Soal2RNM.java Soal3RNM.java
java Soal1RNM
java Soal2RNM
java Soal3RNM
```
