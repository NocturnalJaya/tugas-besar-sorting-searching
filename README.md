# 🏥 IMPLEMENTASI DAN ANALISIS PERBANDINGAN ALGORITMA SORTING DAN SEARCHING

## Studi Kasus: Sistem Pengelolaan Antrean Pasien

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk" alt="Java">
  <img src="https://img.shields.io/badge/Algorithm-Sorting%20%26%20Searching-blue?style=for-the-badge" alt="Sorting and Searching">
  <img src="https://img.shields.io/badge/Data-10.000%20Elements-green?style=for-the-badge" alt="10.000 Elements">
</p>

## 📌 1. DESKRIPSI PROJECT

Project ini merupakan Tugas Besar mata kuliah **Algoritma dan Pemrograman** yang bertujuan untuk mengimplementasikan serta menganalisis perbandingan kinerja algoritma Sorting dan Searching menggunakan bahasa pemrograman Java.

Studi kasus yang digunakan adalah **Sistem Pengelolaan Antrean Pasien**, yaitu pengelolaan data nomor antrean pasien yang disimulasikan menggunakan array satu dimensi (`int[]`).

Dalam sistem ini, algoritma Sorting digunakan untuk mengurutkan nomor antrean pasien secara ascending, sedangkan algoritma Searching digunakan untuk mencari nomor antrean tertentu.

Project ini membandingkan empat algoritma, yaitu:

- Bubble Sort
- Insertion Sort
- Linear Search
- Interpolation Search

Pengujian dilakukan menggunakan beberapa ukuran data untuk mengetahui perbedaan waktu eksekusi dan jumlah perbandingan dari masing-masing algoritma.

## 🎯 2. TUJUAN PROJECT

1. Mengimplementasikan algoritma Sorting dan Searching menggunakan Java.
2. Menerapkan algoritma pada persoalan pengelolaan antrean pasien.
3. Mengukur waktu eksekusi setiap algoritma.
4. Menghitung jumlah perbandingan yang dilakukan.
5. Menganalisis kompleksitas waktu dan ruang menggunakan Big-O.
6. Membandingkan performa algoritma berdasarkan hasil eksperimen.
7. Mengetahui pengaruh ukuran dan kondisi data terhadap kinerja algoritma.

## 🏥 3. STUDI KASUS: ANTREAN PASIEN

Sistem ini menggunakan nomor antrean pasien sebagai data utama yang akan diproses.

Setiap pasien memiliki nomor antrean berupa bilangan integer dengan rentang nilai 1 sampai 10.000.

| Komponen       | Keterangan           |
| -------------- | -------------------- |
| Studi Kasus    | Antrean Pasien       |
| Data Utama     | Nomor Antrean Pasien |
| Tipe Data      | `int[]`              |
| Jumlah Data    | 10.000 elemen        |
| Rentang Nilai  | 1–10.000             |
| Urutan Sorting | Ascending            |
| Sumber Data    | Java Data Generator  |
| Random Seed    | 42                   |

### Data Generator

Data dibangkitkan secara otomatis menggunakan program Data Generator Java dengan `Random(42)` agar hasil pembangkitan data dapat direproduksi.

**Informasi hasil pembangkitan data:**

```text
Jumlah data : 10000
Seed        : 42

20 data pertama:
[1131, 2764, 1249, 8885, 9971, 7526, 1506, 6919, 5520, 8094,
 7183, 7503, 5277, 2293, 4477, 8033, 8457, 6171, 8744, 2210]

Nilai minimum: 1
Nilai maksimum: 10000
```

## ⚙️ 4. ALGORITMA YANG DIGUNAKAN

### 4.1 Sorting

Sorting merupakan proses pengurutan data berdasarkan urutan tertentu. Pada project ini, pengurutan dilakukan secara ascending, yaitu dari nilai terkecil menuju nilai terbesar.

**A. Bubble Sort**

Bubble Sort merupakan algoritma pengurutan yang bekerja dengan membandingkan dua elemen yang bersebelahan. Jika urutannya tidak sesuai, kedua elemen akan ditukar.

Proses tersebut dilakukan secara berulang hingga seluruh data berada dalam urutan yang benar.

**B. Insertion Sort**

Insertion Sort merupakan algoritma pengurutan yang bekerja dengan mengambil satu elemen kemudian menyisipkannya ke posisi yang tepat pada bagian data yang sudah terurut.

| Aspek            | Bubble Sort                    | Insertion Sort    |
| ---------------- | ------------------------------ | ----------------- |
| Prinsip          | Pertukaran elemen bersebelahan | Penyisipan elemen |
| Best Case        | O(n)\*                         | O(n)              |
| Average Case     | O(n²)                          | O(n²)             |
| Worst Case       | O(n²)                          | O(n²)             |
| Space Complexity | O(1)                           | O(1)              |

*Keterangan: Best case Bubble Sort O(n) berlaku jika implementasi menggunakan optimasi penghentian ketika tidak terjadi pertukaran.*

### 4.2 Searching

Searching merupakan proses pencarian suatu nilai tertentu di dalam kumpulan data.

**A. Linear Search**

Linear Search melakukan pencarian dengan memeriksa elemen satu per satu mulai dari indeks pertama hingga target ditemukan atau seluruh data selesai diperiksa.

**B. Interpolation Search**

Interpolation Search merupakan algoritma pencarian yang memperkirakan posisi target berdasarkan nilai target dan rentang nilai pada data.

Algoritma ini membutuhkan data yang telah diurutkan secara ascending.

| Aspek            | Linear Search                  | Interpolation Search        |
| ---------------- | ------------------------------ | --------------------------- |
| Prinsip          | Memeriksa elemen satu per satu | Memperkirakan posisi target |
| Best Case        | O(1)                           | O(1)                        |
| Average Case     | O(n)                           | O(log log n)\*              |
| Worst Case       | O(n)                           | O(n)                        |
| Space Complexity | O(1)                           | O(1)                        |

*Keterangan: Average case Interpolation Search O(log log n) berlaku pada distribusi data yang relatif seragam.*

## 🧪 5. METODOLOGI PENGUJIAN

Pengujian dilakukan menggunakan empat ukuran data untuk mengetahui perubahan performa algoritma berdasarkan jumlah elemen yang diproses.

### 5.1 Ukuran Data

| No. | Ukuran Data |
| --- | ----------: |
| 1   |         100 |
| 2   |       1.000 |
| 3   |       5.000 |
| 4   |      10.000 |

### 5.2 Skenario Pengujian Sorting

Kedua algoritma Sorting diuji menggunakan tiga kondisi data:

- **Random:** Data acak yang dihasilkan oleh Data Generator.
- **Ascending:** Data sudah terurut dari nilai terkecil ke terbesar.
- **Descending:** Data sudah terurut dari nilai terbesar ke terkecil.

### 5.3 Skenario Pengujian Searching

Kedua algoritma Searching diuji menggunakan empat kondisi target:

- **Awal:** Target berada pada posisi awal.
- **Tengah:** Target berada di sekitar posisi tengah.
- **Akhir:** Target berada pada posisi akhir.
- **Tidak Ditemukan:** Target tidak terdapat dalam array.

Linear Search dapat menggunakan data acak maupun terurut, sedangkan Interpolation Search menggunakan data yang sudah terurut secara ascending.

Target yang digunakan dalam perbandingan kedua algoritma harus identik.

### 5.4 Pengukuran Kinerja

Pengukuran waktu eksekusi dilakukan menggunakan `System.nanoTime()` untuk mendapatkan waktu dalam satuan nanosecond (ns).

Setiap skenario dilakukan minimal lima kali pengulangan dan menggunakan nilai rata-rata.

Parameter yang diukur:

1. **Waktu Eksekusi:** Waktu yang diperlukan algoritma untuk menyelesaikan proses.
2. **Jumlah Perbandingan:** Banyaknya pemeriksaan atau perbandingan elemen selama algoritma berjalan.

Pengukuran dilakukan tanpa memasukkan waktu pencetakan data maupun proses input/output.

## 📊 6. HASIL EKSPERIMEN SORTING

Pengujian Sorting dilakukan menggunakan Bubble Sort dan Insertion Sort dengan tiga kondisi data, yaitu Random, Ascending, dan Descending.

### 6.1 Bubble Sort

| Ukuran | Skenario   | Rata-rata Waktu (ns) | Rata-rata Perbandingan |
| -----: | ---------- | -------------------: | ---------------------: |
|    100 | Random     |              339.160 |                  4.884 |
|    100 | Ascending  |                5.800 |                     99 |
|    100 | Descending |              451.580 |                  4.950 |
|  1.000 | Random     |            2.932.180 |                499.122 |
|  1.000 | Ascending  |                2.880 |                    999 |
|  1.000 | Descending |            2.304.360 |                499.500 |
|  5.000 | Random     |           13.638.580 |             12.493.495 |
|  5.000 | Ascending  |                4.500 |                  4.999 |
|  5.000 | Descending |           13.090.420 |             12.497.500 |
| 10.000 | Random     |           48.818.400 |             49.988.097 |
| 10.000 | Ascending  |                4.980 |                  9.999 |
| 10.000 | Descending |           45.423.040 |             49.995.000 |

### 6.2 Insertion Sort

| Ukuran | Skenario   | Rata-rata Waktu (ns) | Rata-rata Perbandingan |
| -----: | ---------- | -------------------: | ---------------------: |
|    100 | Random     |               97.800 |                  2.714 |
|    100 | Ascending  |                7.780 |                     99 |
|    100 | Descending |              174.840 |                  4.950 |
|  1.000 | Random     |            1.743.500 |                250.032 |
|  1.000 | Ascending  |               27.380 |                    999 |
|  1.000 | Descending |              743.980 |                499.496 |
|  5.000 | Random     |            2.380.780 |              6.288.189 |
|  5.000 | Ascending  |               12.380 |                  4.999 |
|  5.000 | Descending |            5.044.800 |             12.497.286 |
| 10.000 | Random     |            8.520.120 |             24.972.159 |
| 10.000 | Ascending  |               14.280 |                  9.999 |
| 10.000 | Descending |           16.553.500 |             49.993.730 |

## 🔎 7. HASIL EKSPERIMEN SEARCHING

Pengujian Searching dilakukan menggunakan Linear Search dan Interpolation Search dengan empat kondisi target, yaitu Awal, Tengah, Akhir, dan Tidak Ditemukan.

### 7.1 Linear Search

| Ukuran | Posisi Target   | Waktu Rata-rata (ns) | Perbandingan | Indeks |
| -----: | --------------- | -------------------: | -----------: | -----: |
|    100 | Awal            |                3.640 |            1 |      0 |
|    100 | Tengah          |                1.780 |           51 |     50 |
|    100 | Akhir           |                3.120 |          100 |     99 |
|    100 | Tidak Ditemukan |                3.420 |          100 |     -1 |
|  1.000 | Awal            |                  240 |            1 |      0 |
|  1.000 | Tengah          |               14.980 |          501 |    500 |
|  1.000 | Akhir           |               30.140 |        1.000 |    999 |
|  1.000 | Tidak Ditemukan |               39.980 |        1.000 |     -1 |
|  5.000 | Awal            |                  420 |            1 |      0 |
|  5.000 | Tengah          |               69.840 |        2.501 |  2.500 |
|  5.000 | Akhir           |              131.060 |        4.998 |  4.997 |
|  5.000 | Tidak Ditemukan |              125.420 |        5.000 |     -1 |
| 10.000 | Awal            |                  560 |            1 |      0 |
| 10.000 | Tengah          |               14.600 |        5.000 |  4.999 |
| 10.000 | Akhir           |               30.460 |        9.998 |  9.997 |
| 10.000 | Tidak Ditemukan |               28.800 |       10.000 |     -1 |

### 7.2 Interpolation Search

| Ukuran | Posisi Target   | Waktu Rata-rata (ns) | Perbandingan | Indeks |
| -----: | --------------- | -------------------: | -----------: | -----: |
|    100 | Awal            |                1.220 |            3 |      0 |
|    100 | Tengah          |                  580 |            7 |     50 |
|    100 | Akhir           |                  340 |            3 |     99 |
|    100 | Tidak Ditemukan |                  280 |            2 |     -1 |
|  1.000 | Awal            |                  420 |            3 |      0 |
|  1.000 | Tengah          |                  800 |           11 |    500 |
|  1.000 | Akhir           |                  340 |            3 |    999 |
|  1.000 | Tidak Ditemukan |                  440 |            2 |     -1 |
|  5.000 | Awal            |                  480 |            3 |      0 |
|  5.000 | Tengah          |                  680 |           11 |  2.500 |
|  5.000 | Akhir           |                  280 |            3 |  4.999 |
|  5.000 | Tidak Ditemukan |                  300 |            2 |     -1 |
| 10.000 | Awal            |                  520 |            3 |      0 |
| 10.000 | Tengah          |                  720 |           11 |  5.000 |
| 10.000 | Akhir           |                  400 |            3 |  9.999 |
| 10.000 | Tidak Ditemukan |                  260 |            2 |     -1 |

## 📈 8. VISUALISASI HASIL EKSPERIMEN

Empat grafik berikut digunakan untuk memperlihatkan perbandingan performa algoritma berdasarkan ukuran data 100, 1.000, 5.000, dan 10.000 elemen.

### 8.1 Perbandingan Waktu Eksekusi Sorting

Grafik ini memperlihatkan perbandingan waktu eksekusi Bubble Sort dan Insertion Sort pada kondisi data Random.



### 8.2 Perbandingan Jumlah Perbandingan Sorting

Grafik ini menunjukkan jumlah perbandingan yang dilakukan Bubble Sort dan Insertion Sort selama proses pengurutan.



### 8.3 Perbandingan Waktu Eksekusi Searching

Grafik ini menunjukkan perbandingan waktu eksekusi Linear Search dan Interpolation Search dengan target berada di posisi Tengah.



### 8.4 Perbandingan Jumlah Perbandingan Searching

Grafik ini memperlihatkan perbedaan jumlah pemeriksaan elemen antara Linear Search dan Interpolation Search pada target Tengah.



## 📈 9. ANALISIS HASIL EKSPERIMEN

### 9.1 Analisis Sorting

Berdasarkan hasil pengujian, Insertion Sort menunjukkan performa lebih baik dibandingkan Bubble Sort pada kondisi data Random.

Pada ukuran 10.000 elemen:

| Parameter           |   Bubble Sort | Insertion Sort |
| ------------------- | ------------: | -------------: |
| Waktu Eksekusi      | 48.818.400 ns |   8.520.120 ns |
| Jumlah Perbandingan |    49.988.097 |     24.972.159 |

Insertion Sort membutuhkan waktu dan jumlah perbandingan lebih sedikit dibandingkan Bubble Sort pada pengujian tersebut.

Pada kondisi Ascending, kedua algoritma menunjukkan jumlah perbandingan yang sama, yaitu 9.999 untuk 10.000 elemen.

Pada kondisi Descending, jumlah perbandingan kedua algoritma mendekati nilai maksimum. Hal ini terjadi karena elemen harus diproses dalam urutan yang berlawanan dengan urutan yang diinginkan.

Hasil ini menunjukkan bahwa kondisi awal data berpengaruh terhadap performa algoritma Sorting.

### 9.2 Analisis Searching

Berdasarkan hasil pengujian, Interpolation Search menunjukkan jumlah perbandingan yang lebih sedikit dibandingkan Linear Search pada dataset yang diuji.

Pada ukuran 10.000 elemen dengan target Tengah:

| Parameter           | Linear Search | Interpolation Search |
| ------------------- | ------------: | -------------------: |
| Waktu Eksekusi      |     14.600 ns |               720 ns |
| Jumlah Perbandingan |         5.000 |                   11 |

Pada kondisi Tidak Ditemukan:

| Parameter           | Linear Search | Interpolation Search |
| ------------------- | ------------: | -------------------: |
| Waktu Eksekusi      |     28.800 ns |               260 ns |
| Jumlah Perbandingan |        10.000 |                    2 |

Linear Search harus memeriksa elemen secara berurutan, sedangkan Interpolation Search memperkirakan posisi target berdasarkan nilai data.

Hasil tersebut menunjukkan bahwa Interpolation Search lebih efisien dalam jumlah pemeriksaan pada dataset yang digunakan.

Namun, performa Interpolation Search juga dipengaruhi oleh distribusi nilai data. Oleh karena itu, hasil tersebut tidak berarti Interpolation Search selalu lebih cepat dalam semua kondisi.

### 9.3 Perbandingan Karakteristik Algoritma

| Algoritma            | Karakteristik                           | Hasil Pengujian                                    |
| -------------------- | --------------------------------------- | -------------------------------------------------- |
| Bubble Sort          | Membandingkan elemen bersebelahan       | Perbandingan tinggi pada Random dan Descending     |
| Insertion Sort       | Menyisipkan elemen ke posisi yang tepat | Lebih efisien pada Random                          |
| Linear Search        | Memeriksa elemen secara berurutan       | Pemeriksaan meningkat sesuai posisi target         |
| Interpolation Search | Memperkirakan posisi target             | Pemeriksaan relatif sedikit pada dataset pengujian |

## 📐 10. ANALISIS KOMPLEKSITAS BIG-O

Kompleksitas algoritma digunakan untuk mengetahui kebutuhan waktu dan ruang berdasarkan jumlah data yang diproses.

| Algoritma            | Best Case | Average Case     | Worst Case | Space Complexity |
| -------------------- | --------- | ---------------- | ---------- | ---------------- |
| Bubble Sort\*        | O(n)      | O(n²)            | O(n²)      | O(1)             |
| Insertion Sort       | O(n)      | O(n²)            | O(n²)      | O(1)             |
| Linear Search        | O(1)      | O(n)             | O(n)       | O(1)             |
| Interpolation Search | O(1)      | O(log log n)\*\* | O(n)       | O(1)             |

**Keterangan:**

- O(1): Kompleksitas konstan.
- O(n): Kompleksitas linear.
- O(n²): Kompleksitas kuadratik.
- O(log log n): Kompleksitas logaritmik ganda.

*Best case Bubble Sort O(n) berlaku jika menggunakan optimasi penghentian ketika tidak terjadi pertukaran.*

\**Average case Interpolation Search O(log log n) berlaku pada data yang terurut dan memiliki distribusi nilai relatif seragam.*

Analisis kompleksitas menunjukkan bahwa pemilihan algoritma harus mempertimbangkan ukuran, kondisi, dan distribusi data yang diproses.

## 📁 11. STRUKTUR REPOSITORY

Berikut struktur direktori yang digunakan sebagai rekomendasi pengorganisasian project:

```text
tugas-besar-sorting-searching/
│
├── README.md
│
├── src/
│   ├── DataGenerator.java
│   ├── BubbleSort.java
│   ├── InsertionSort.java
│   ├── LinearSearch.java
│   ├── InterpolationSearch.java
│   └── Main.java
│
├── results/
│   ├── sorting_results.csv
│   └── searching_results.csv
│
├── graphs/
│   ├── 01-waktu-sorting.png
│   ├── 02-perbandingan-sorting.png
│   ├── 03-waktu-searching.png
│   └── 04-perbandingan-searching.png
│
└── video/
    └── demo-program.mp4
```

*Catatan: Sesuaikan nama dan struktur folder dengan file yang benar-benar tersedia di repository.*

## 🛠️ 12. TEKNOLOGI YANG DIGUNAKAN

- **Java** — Bahasa pemrograman utama untuk implementasi algoritma.
- **JDK (Java Development Kit)** — Lingkungan untuk menjalankan dan mengembangkan program Java.
- **IntelliJ IDEA / Visual Studio Code** — Lingkungan pengembangan program.
- **Git & GitHub** — Pengelolaan dan penyimpanan source code.
- **Matplotlib** — Visualisasi grafik hasil eksperimen jika grafik dibuat menggunakan Python.

## ▶️ 13. CARA MENJALANKAN PROGRAM

1. Clone repository:

```bash
git clone https://github.com/NocturnalJaya/tugas-besar-sorting-searching.git
```

2. Masuk ke direktori project:

```bash
cd tugas-besar-sorting-searching
```

3. Buka project menggunakan IntelliJ IDEA atau Visual Studio Code.

4. Pastikan Java Development Kit (JDK) sudah terpasang.

5. Jalankan file utama `Main.java` sesuai struktur program.

6. Amati hasil pembangkitan data, pengurutan, pencarian, waktu eksekusi, dan jumlah perbandingan.

## 📝 14. KESIMPULAN

Berdasarkan implementasi dan hasil eksperimen pada studi kasus Sistem Pengelolaan Antrean Pasien, dapat disimpulkan bahwa setiap algoritma Sorting dan Searching memiliki karakteristik serta tingkat efisiensi yang berbeda.

Pada proses Sorting, Insertion Sort menunjukkan performa lebih baik dibandingkan Bubble Sort pada data Random berdasarkan waktu eksekusi dan jumlah perbandingan dalam pengujian ini.

Pada proses Searching, Interpolation Search menunjukkan jumlah pemeriksaan yang lebih sedikit dibandingkan Linear Search pada dataset yang diuji, terutama untuk target Tengah, Akhir, dan Tidak Ditemukan.

Eksperimen ini menunjukkan bahwa pemilihan algoritma yang tepat dapat membantu meningkatkan efisiensi pengolahan data, khususnya ketika jumlah data semakin besar.

Hasil pengujian juga memperlihatkan bahwa kompleksitas algoritma, kondisi data, dan distribusi nilai merupakan faktor penting dalam menentukan performa suatu algoritma.

Dengan adanya implementasi dan analisis perbandingan ini, mahasiswa dapat memahami cara kerja, karakteristik, serta efisiensi masing-masing algoritma Sorting dan Searching melalui pengujian secara langsung.

## 👥 15. ANGGOTA KELOMPOK

**Kelompok [Nomor Kelompok]**

| No. | Nama Anggota           | NIM             |
| --- | ---------------------- | --------------- |
| 1   | Kevin Maulana S.M      | 202510370110163 |
| 2   | Rahmat Hadi Wijaya     | 202510370110171 |
| 3   | Raditya Putra Widiarso | 202510370110208 |

## 🎓 16. INFORMASI AKADEMIK

- **Mata Kuliah:** Algoritma dan Pemrograman
- **Program Studi:** Informatika
- **Universitas:** Universitas Muhammadiyah Malang
- **Tahun Akademik:** 2026

## 🎥 17. VIDEO DEMONSTRASI

Video demonstrasi program akan menampilkan:

1. Studi kasus dan data yang digunakan.
2. Proses pembangkitan data menggunakan Data Generator.
3. Implementasi Bubble Sort dan Insertion Sort.
4. Implementasi Linear Search dan Interpolation Search.
5. Hasil pengukuran dan perbandingan kinerja algoritma.

**Link Video Demonstrasi:** [Tambahkan link video di sini]

---

\<p align="center">
&#x20; \<b>TUGAS BESAR ALGORITMA DAN PEMROGRAMAN\</b>\<br>
&#x20; Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching\<br>\<br>
&#x20; Universitas Muhammadiyah Malang
\</p>
