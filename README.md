# Sistem Reservasi Board Game Cafe (Java Swing)

Project UAS Mata Kuliah Struktur Data — Aplikasi desktop interaktif berbasis Java Swing untuk mengelola reservasi meja, ketersediaan unit board game, serta antrean pelanggan menggunakan implementasi struktur data manual tanpa library koleksi Java (`ArrayList`, `HashMap`, `LinkedList`).

## Identitas Mahasiswa
- **Nama:** Ahmad Abdul Rahman
- **NIM:** 250605110066
- **Kelas:** Data Structure Practicum B
- **Semester / Tahun:** Semester 3 / Tahun 2026

## Struktur Data yang Diimplementasikan
1. **Array 1 Dimensi (`BoardGame[]`)**: Menyimpan katalog tetap 4 jenis permainan (`BG01`–`BG04`) beserta stok unit yang tersedia.
2. **Hash Table dengan Linear Probing (`BookingHashTable`)**: Menyimpan transaksi reservasi aktif pada 5 slot memori (indeks 0–4) menggunakan fungsi hash penjumlahan ASCII kode booking modulo 5 dan penanda *tombstone* (`isDeleted`) saat penghapusan data.
3. **Queue FIFO (`WaitingQueue`)**: Mengelola daftar tunggu (*waiting list*) pelanggan berbasis *linked node* (`front` & `rear`) saat seluruh meja penuh (`0/4`), serta melakukan *auto-dequeue* ketika ada pelanggan yang *check-out*.

## Struktur Berkas Program
```text
src/
└── boardgamecafe/
    ├── BoardGame.java
    ├── Reservation.java
    ├── BookingHashTable.java
    ├── WaitingNode.java
    ├── WaitingQueue.java
    └── BoardGameCafeGUI.java
```

## Cara Menjalankan Program
1. Pastikan **Java Development Kit (JDK 8 atau lebih baru)** sudah terpasang di komputer.
2. Buka terminal / Command Prompt di dalam folder `src`, lalu lakukan kompilasi seluruh file Java:
   ```bash
   javac boardgamecafe/*.java
   ```
3. Jalankan aplikasi utama:
   ```bash
   java boardgamecafe.BoardGameCafeGUI
   ```
