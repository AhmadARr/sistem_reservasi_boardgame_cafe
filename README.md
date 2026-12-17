# Sistem Reservasi Board Game Cafe

Aplikasi desktop berbasis **Java Swing** untuk mengelola operasional reservasi meja, peminjaman permainan, pencarian transaksi, antrean pelanggan (*waiting list*), hingga proses *check-out* di Board Game Cafe secara *real-time*.

Project ini dibuat untuk memenuhi tugas **UAS Praktikum Struktur Data** dengan seluruh struktur data diimplementasikan **100% secara manual dari nol** tanpa menggunakan *library* koleksi bawaan Java (`ArrayList`, `HashMap`, atau `LinkedList`).

---

## Identitas Pengembang

- **Nama:** Ahmad Abdul Rahman
- **NIM:** 250605110066
- **Repository:** [sistem_reservasi_boardgame_cafe](https://github.com/AhmadARr/sistem_reservasi_boardgame_cafe)

---

## Fitur Utama

- **Katalog & Stok Real-Time:** Menampilkan 4 jenis board game beserta jumlah unit yang tersedia.
- **Reservasi Otomatis:** Membuat kode booking berurutan secara otomatis (`BK01`, `BK02`, `BK03`, dst.) serta menampilkan hasil perhitungan indeks hash awal.
- **Validasi Stok & Meja Penuh:** Menolak reservasi jika stok game habis, dan menawarkan fitur **Waiting List** jika seluruh meja terisi penuh (`0/4`).
- **Pencarian Cepat ($O(1)$):** Mencari data transaksi aktif berdasarkan kode booking (tidak peka huruf besar/kecil).
- **Check-Out & Auto-Dequeue:** Saat pelanggan selesai bermain, data dihapus dari Hash Table, stok meja & game dikembalikan, lalu antrean paling depan otomatis dipanggil masuk ke meja jika stok game-nya tersedia.
- **Visualisasi Memori Struktur Data:** Menampilkan isi slot array **Hash Table** (`Indeks [0]`–`[4]`) dan urutan **Queue FIFO** secara langsung.

---

## Arsitektur & Struktur Data

### 1. Array 1 Dimensi (`BoardGame[]`)
Menyimpan katalog tetap berisi **4 jenis permainan** (`BG01`–`BG04`):

| Kode Game | Nama Board Game | Stok Awal |
| :--- | :--- | :---: |
| `BG01` | Catan | 2 unit |
| `BG02` | Uno Stacko | 3 unit |
| `BG03` | Monopoly | 2 unit |
| `BG04` | Exploding Kittens | 2 unit |

### 2. Hash Table + Linear Probing (`BookingHashTable`)
- Menyimpan reservasi aktif menggunakan array `Reservation[] table` berkapasitas **5 slot** (`Indeks [0]`–`[4]`) untuk maksimal **4 meja** (1 slot sebagai *buffer* agar tidak terjadi *infinite loop* saat *probing*).
- **Fungsi Hash:** Menjumlahkan nilai desimal ASCII tiap karakter pada `kodeBooking`, lalu dimodulo kapasitas tabel (`hash % 5`).
- **Penanganan Tabrakan (*Collision Resolution*):** Menggunakan **Linear Probing** secara melingkar dengan rumus `(initialIndex + step) % capacity`.
- **Tombstone (`boolean[] isDeleted`):** Menandai slot bekas dihapus agar rantai pencarian *Linear Probing* tidak terputus ketika data lain yang pernah bergeser dicari kembali.

### 3. Queue FIFO berbasis Linked Node (`WaitingQueue`)
- Mengelola daftar tunggu menggunakan *singly linked list* manual dengan pointer **`front`** (depan) dan **`rear`** (belakang).
- Menerapkan prinsip **FIFO (*First-In, First-Out*)**:
  - `enqueue()` menambahkan pelanggan baru ke belakang (`rear`) dalam waktu $O(1)$.
  - `peek()` mengintip pelanggan terdepan (`front`) untuk mengecek ketersediaan stok game sebelum dipanggil.
  - `dequeue()` mengeluarkan pelanggan terdepan (`front`) saat meja kosong dan game tersedia.

---

## Kompleksitas Waktu (Big-O)

| Struktur Data | Operasi | Rata-Rata | Kasus Terburuk |
| :--- | :--- | :---: | :---: |
| **Hash Table** (`BookingHashTable`) | `insert`, `search`, `delete` | $O(1)$ | $O(n)$ *(dengan $n = 5$)* |
| **Queue FIFO** (`WaitingQueue`) | `enqueue`, `dequeue`, `peek` | $O(1)$ | $O(1)$ |
| **Array 1D** (`katalogGame`) | `cariGame` (linear search) | $O(m)$ *(dengan $m = 4$)* | $O(m)$ |

---

## Struktur Folder & Berkas

```text
sistem_reservasi_boardgame_cafe/
├── laporan/                  # Dokumen laporan project UAS
├── screenshots/              # Tangkapan layar antarmuka & hasil pengujian
├── src/
│   └── boardgamecafe/
│       ├── BoardGame.java          # Model item katalog permainan
│       ├── Reservation.java        # Model transaksi reservasi aktif
│       ├── BookingHashTable.java   # Implementasi Hash Table + Linear Probing
│       ├── WaitingNode.java        # Node linked list untuk antrean
│       ├── WaitingQueue.java       # Implementasi Queue FIFO (enqueue, peek, dequeue)
│       └── BoardGameCafeGUI.java   # Main class & antarmuka Java Swing (4 tab)
└── README.md
```

---

## Prasyarat (Requirements)

- **Java Development Kit (JDK)** versi 8 atau lebih baru (disarankan JDK 17 atau JDK 21).
- Cek apakah Java sudah terinstal melalui **Terminal / Command Prompt (CMD)**:
  ```bash
  java -version
  javac -version
  ```
- *(Opsional)* IDE Java seperti **Apache NetBeans**, **Visual Studio Code** (*Extension Pack for Java*), atau **IntelliJ IDEA**.

---

## Langkah-Langkah Menjalankan Program

### 1. Unduh atau Clone Repository

**Cara A — Menggunakan Git:**
```bash
git clone [https://github.com/AhmadARr/sistem_reservasi_boardgame_cafe.git](https://github.com/AhmadARr/sistem_reservasi_boardgame_cafe.git)
cd sistem_reservasi_boardgame_cafe
```

**Cara B — Unduh ZIP (Tanpa Git):**
1. Klik tombol hijau **`<> Code`** di halaman utama repository ini.
2. Pilih **Download ZIP**.
3. Ekstrak file ZIP tersebut ke folder pilihan Anda.

### 2. Kompilasi & Jalankan (Pilih Salah Satu Cara)

#### Opsi A: Terminal / Command Prompt (Paling Cepat)
1. Buka Terminal / CMD di **folder utama project** (`sistem_reservasi_boardgame_cafe`).
2. Kompilasi seluruh file `.java`:
   ```bash
   javac -d out src/boardgamecafe/*.java
   ```
3. Jalankan program utama:
   ```bash
   java -cp out boardgamecafe.BoardGameCafeGUI
   ```

#### Opsi B: Apache NetBeans
1. Buka **Apache NetBeans**.
2. Klik **File > New Project...** → pilih **Java with Ant** > **Java Application** → klik **Next**.
3. Beri nama project (misal `BoardGameCafe`), **hapus centang** *Create Main Class*, lalu klik **Finish**.
4. Salin folder `boardgamecafe` dari `src/boardgamecafe` ke dalam **`Source Packages`** pada project NetBeans Anda.
5. Klik kanan pada **`BoardGameCafeGUI.java`** → pilih **Run File** (atau tekan **`Shift + F6`**).

#### Opsi C: Visual Studio Code (VS Code)
1. Buka folder `sistem_reservasi_boardgame_cafe` di VS Code.
2. Pastikan ekstensi **Extension Pack for Java** sudah terinstal.
3. Buka file **`src/boardgamecafe/BoardGameCafeGUI.java`**.
4. Klik tombol **Run** di atas method `public static void main(String[] args)` atau ikon ▶ *Play* di pojok kanan atas.

---

## Panduan Penggunaan & Skenario Pengujian

1. **Tab 1 — Katalog & Stok:** Periksa kondisi awal (**Sisa Stok Meja: 4 / 4**) dan 4 board game yang tersedia.
2. **Tab 2 — Buat Reservasi:**
   - Tambahkan 4 pemesan berbeda untuk mendapatkan `BK01`–`BK04` hingga meja penuh (`0/4`).
   - Tambahkan pemesan ke-5 → dialog **Waiting List** muncul → klik **Yes** untuk memasukkannya ke **Queue FIFO**.
3. **Tab 3 — Cari & Check-Out:**
   - Masukkan kode booking (contoh: `BK03` atau `bk03`) → klik **Cari Data**.
   - Klik **Selesai Bermain / Check-Out Sekarang**. Sistem akan menghapus `BK03` dari Hash Table, mengembalikan stok, dan otomatis memproses antrean terdepan menjadi `BK05`.
4. **Tab 4 — Hash Table & Queue:**
   - Pantau posisi tiap kode booking di `Indeks [0]`–`[4]` serta perubahan urutan antrean secara *real-time*.

### Contoh Perhitungan Fungsi Hash (`ASCII % 5`)

| Kode Booking | Penjumlahan ASCII | Total | Modulo 5 | Indeks Awal |
| :--- | :--- | :---: | :---: | :---: |
| `BK01` | `66 + 75 + 48 + 49` | `238` | `238 % 5` | **Indeks [3]** |
| `BK02` | `66 + 75 + 48 + 50` | `239` | `239 % 5` | **Indeks [4]** |
| `BK03` | `66 + 75 + 48 + 51` | `240` | `240 % 5` | **Indeks [0]** |
| `BK04` | `66 + 75 + 48 + 52` | `241` | `241 % 5` | **Indeks [1]** |
| `BK05` | `66 + 75 + 48 + 53` | `242` | `242 % 5` | **Indeks [2]** |
| `BK06` | `66 + 75 + 48 + 54` | `243` | `243 % 5` | **Indeks [3]** *(Collision → Linear Probing)* |

---

## Mengatasi Masalah Umum (Troubleshooting)

- **`'javac' is not recognized`:** Pastikan JDK sudah terinstal dan path `bin` JDK sudah ditambahkan ke *Environment Variables (`PATH`)*, lalu *restart* Terminal/CMD.
- **`Could not find or load main class`:** Pastikan perintah `java -cp out boardgamecafe.BoardGameCafeGUI` dijalankan dari **folder utama project** (sejajar dengan folder `src` dan `out`), bukan dari dalam folder `src`.
