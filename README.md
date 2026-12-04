## Sistem Manajemen Data Mahasiswa (Java Swing GUI + CSV)

Identitas 

Nama: Muhammad Azzam Al Farizi

NIM: L0125023

Kelas: C

---

## Deskripsi Program
Aplikasi desktop berbasis Java Swing untuk melakukan pengelolaan data mahasiswa (CRUD: Create, Read, Update, Delete) yang ditampilkan dalam bentuk tabel (`JTable`) dan disimpan secara permanen ke dalam file berformat CSV (`data_mahasiswa.csv`).

## Konsep Pemrograman yang Diterapkan
1. Collections (`ArrayList<Mahasiswa>`):
Menyimpan dan memanipulasi daftar objek mahasiswa di memori sebelum dirender ke tabel atau ditulis ke file.
2. File I/O Operation (`BufferedReader` & `BufferedWriter`):
Membaca data dari `data_mahasiswa.csv` saat aplikasi dibuka dan menulis ulang seluruh perubahan ke file CSV secara otomatis.
3. Java Exception Handling (`try-catch` & `IllegalArgumentException`):
Menangani kesalahan input (field kosong, format IPK bukan angka, atau rentang IPK di luar `0.00 - 4.00`) serta kesalahan akses file (`IOException`).
4. String Operation:
   * `trim()` untuk membersihkan spasi berlebih pada input.
   * `toUpperCase()` untuk menstandarkan format NIM.
   * `split(",")` untuk mem-parsing setiap baris data dari file CSV.
   * `contains()` untuk fitur pencarian data secara *real-time*.

---

## Cara Menjalankan Program
1. Pastikan JDK (Java Development Kit) sudah terinstal.
2. Buka terminal di dalam folder `src/`:
   ```bash
   javac *.java
   java Main

## Screenshot Hasil Program
<img width="1566" height="1020" alt="tampilan_utama" src="https://github.com/user-attachments/assets/67415530-0b13-410d-9ff6-44c933d6ae07" />
<img width="1578" height="1021" alt="fitur_hapus" src="https://github.com/user-attachments/assets/154095dc-e6eb-4578-b1cc-a3a79f2d4a70" />
<img width="1566" height="1016" alt="fitur_pencarian" src="https://github.com/user-attachments/assets/504415e6-ddf4-4310-a494-d4c048196e48" />
<img width="1577" height="1028" alt="fitur_update" src="https://github.com/user-attachments/assets/d18eddad-4d7d-47c8-884f-ef170467dcd2" />
