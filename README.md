
# Tugas Besar Algoritma dan Pemrograman

## Sistem Antrean Pasien

Implementasi algoritma Sorting dan Searching menggunakan bahasa pemrograman Java dengan studi kasus sistem antrean pasien.

## Informasi Proyek

| Keterangan | Detail |
|---|---|
| Studi Kasus | Antrean Pasien |
| Bahasa Pemrograman | Java |
| Build Tool | Apache Maven |
| Jumlah Data | 10.000 |
| Rentang Data | 1–10.000 |

## Algoritma yang Digunakan

### Sorting
1. Bubble Sort
2. Insertion Sort

### Searching
1. Linear Search
2. Interpolation Search

## Struktur Proyek

```text
tugas-besar-sorting-searching/
├── src/
│   └── main/
│       └── java/
│           └── id/
│               └── jaya/
│                   └── sortingsearching/
│                       ├── Main.java
│                       ├── DataGenerator.java
│                       ├── SortingAlgorithms.java
│                       ├── SearchingAlgorithms.java
│                       ├── BenchmarkRunner.java
│                       └── ExperimentResult.java
├── results/
├── pom.xml
├── .gitignore
└── README.md
```

## Persyaratan

- JDK 17 atau lebih baru
- Apache Maven

## Cara Menjalankan Program

### 1. Clone Repository

```bash
git clone URL_REPOSITORY
```

### 2. Masuk ke Direktori Proyek

```bash
cd tugas-besar-sorting-searching
```

### 3. Compile Program

```bash
mvn clean compile
```

### 4. Jalankan Program

Untuk Windows PowerShell:

```powershell
mvn exec:java "-Dexec.mainClass=id.jaya.sortingsearching.Main"
```

## Eksperimen

Program menjalankan pengujian dengan konfigurasi:

### Sorting
- Ukuran data: 100, 1.000, 5.000, dan 10.000.
- Kondisi data: Random, Ascending, dan Descending.
- Algoritma: Bubble Sort dan Insertion Sort.

### Searching
- Ukuran data: 100, 1.000, 5.000, dan 10.000.
- Posisi target: Awal, Tengah, Akhir, dan Tidak Ditemukan.
- Algoritma: Linear Search dan Interpolation Search.

Setiap pengujian dilakukan sebanyak lima kali.

## Output Program

Program menampilkan hasil eksperimen pada terminal dan menghasilkan dua file CSV:

- `results/sorting_results.csv`
- `results/searching_results.csv`

File CSV dibuat secara otomatis setelah eksperimen selesai.

---

**Tugas Besar Algoritma dan Pemrograman**
