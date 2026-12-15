package boardgamecafe;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class BoardGameCafeGUI extends JFrame {

    // Data & Struktur Data
    private int stokMeja = 4;
    private int counterBooking = 1;

    private final BoardGame[] katalogGame = {
        new BoardGame("BG01", "Catan", 2),
        new BoardGame("BG02", "Uno Stacko", 3),
        new BoardGame("BG03", "Monopoly", 2),
        new BoardGame("BG04", "Exploding Kittens", 2)
    };

    private final BookingHashTable bookingTable = new BookingHashTable(5);
    private final WaitingQueue waitingQueue = new WaitingQueue();

    // Komponen UI
    private JLabel lblStokMeja;
    private JLabel lblStatusKatalog;
    private JLabel lblStatusStruktur;
    private DefaultTableModel modelKatalog, modelHash, modelQueue;
    private JTextField txtNamaPemesan, txtCariKode;
    private JComboBox<String> cmbPilihGame;
    private JTextArea txtLogReservasi, txtHasilCari;
    private JButton btnCheckOut;
    private String kodeAktifDitemukan = null;

    public BoardGameCafeGUI() {
        setTitle("Sistem Reservasi Board Game Cafe (Java Swing)");
        setSize(900, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        refreshSemuaTampilan();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // --- HEADER ATAS ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(92, 61, 46));
        headerPanel.setBorder(new EmptyBorder(15, 22, 15, 22));

        JLabel lblJudul = new JLabel("SISTEM RESERVASI BOARD GAME CAFE");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 19));
        lblJudul.setForeground(Color.WHITE);

        lblStokMeja = new JLabel("Sisa Stok Meja: 4 / 4");
        lblStokMeja.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblStokMeja.setForeground(new Color(255, 224, 130));

        headerPanel.add(lblJudul, BorderLayout.WEST);
        headerPanel.add(lblStokMeja, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // --- TAB MENU UTAMA ---
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));

        tabbedPane.addTab("1. Katalog & Stok", buatPanelKatalog());
        tabbedPane.addTab("2. Buat Reservasi", buatPanelReservasi());
        tabbedPane.addTab("3. Cari & Check-Out", buatPanelCariCheckout());
        tabbedPane.addTab("4. Hash Table & Queue", buatPanelStrukturData());

        add(tabbedPane, BorderLayout.CENTER);
    }

    // =========================================================
    // TAB 1: KATALOG & STOK
    // =========================================================
    private JPanel buatPanelKatalog() {
        JPanel wrapper = new JPanel(new BorderLayout());

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 18, 15, 18));

        JLabel lblInfo = new JLabel("Daftar Katalog Board Game Tersedia:");
        lblInfo.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(lblInfo, BorderLayout.NORTH);

        String[] kolom = {"Kode Game", "Nama Board Game", "Stok Tersedia"};
        modelKatalog = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabelKatalog = new JTable(modelKatalog);
        tabelKatalog.setRowHeight(32);
        tabelKatalog.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabelKatalog.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        // Rata tengah untuk kolom Kode Game & Stok Tersedia
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tabelKatalog.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tabelKatalog.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        panel.add(new JScrollPane(tabelKatalog), BorderLayout.CENTER);
        wrapper.add(panel, BorderLayout.CENTER);

        // Status bar bawah
        lblStatusKatalog = new JLabel("Katalog dimuat: 4 item board game tersedia.");
        lblStatusKatalog.setBorder(new EmptyBorder(6, 12, 6, 12));
        lblStatusKatalog.setFont(new Font("SansSerif", Font.PLAIN, 12));
        wrapper.add(lblStatusKatalog, BorderLayout.SOUTH);

        return wrapper;
    }

    // =========================================================
    // TAB 2: BUAT RESERVASI
    // =========================================================
    private JPanel buatPanelReservasi() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 18, 0));
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));

        // Kiri: Formulir Reservasi Baru
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Formulir Reservasi Baru"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblNama = new JLabel("Nama Pemesan:");
        lblNama.setFont(new Font("SansSerif", Font.PLAIN, 14));
        formPanel.add(lblNama, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        txtNamaPemesan = new JTextField(20);
        txtNamaPemesan.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtNamaPemesan.setPreferredSize(new Dimension(250, 34));
        formPanel.add(txtNamaPemesan, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblGame = new JLabel("Pilih Board Game:");
        lblGame.setFont(new Font("SansSerif", Font.PLAIN, 14));
        formPanel.add(lblGame, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        cmbPilihGame = new JComboBox<>();
        for (BoardGame bg : katalogGame) {
            cmbPilihGame.addItem(bg.kodeGame + " - " + bg.namaGame);
        }
        cmbPilihGame.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cmbPilihGame.setPreferredSize(new Dimension(250, 34));
        formPanel.add(cmbPilihGame, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.insets = new Insets(16, 12, 8, 12);
        JButton btnSimpan = new JButton("Proses Reservasi");
        btnSimpan.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSimpan.setBackground(new Color(46, 125, 50));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setPreferredSize(new Dimension(250, 38));
        btnSimpan.addActionListener(e -> aksiBuatReservasi());
        formPanel.add(btnSimpan, gbc);

        // Kanan: Bukti Transaksi & Proses Hashing
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBorder(BorderFactory.createTitledBorder("Bukti Transaksi & Proses Hashing"));
        txtLogReservasi = new JTextArea();
        txtLogReservasi.setEditable(false);
        txtLogReservasi.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtLogReservasi.setMargin(new Insets(10, 12, 10, 12));
        logPanel.add(new JScrollPane(txtLogReservasi), BorderLayout.CENTER);

        panel.add(formPanel);
        panel.add(logPanel);
        return panel;
    }

    // =========================================================
    // TAB 3: CARI & CHECK-OUT
    // =========================================================
    private JPanel buatPanelCariCheckout() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));

        // Panel Pencarian Atas
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        topPanel.setBorder(BorderFactory.createTitledBorder("Pencarian Data Booking (Hash Table)"));

        JLabel lblCari = new JLabel("Masukkan Kode Booking:");
        lblCari.setFont(new Font("SansSerif", Font.PLAIN, 14));
        topPanel.add(lblCari);

        txtCariKode = new JTextField(14);
        txtCariKode.setFont(new Font("SansSerif", Font.BOLD, 14));
        txtCariKode.setPreferredSize(new Dimension(160, 32));
        topPanel.add(txtCariKode);

        JButton btnCari = new JButton("Cari Data");
        btnCari.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCari.setPreferredSize(new Dimension(100, 32));
        btnCari.addActionListener(e -> aksiCariBooking());
        topPanel.add(btnCari);

        panel.add(topPanel, BorderLayout.NORTH);

        // Tengah: Detail Reservasi Aktif
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBorder(BorderFactory.createTitledBorder("Detail Reservasi Aktif"));
        txtHasilCari = new JTextArea();
        txtHasilCari.setEditable(false);
        txtHasilCari.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtHasilCari.setBackground(new Color(253, 248, 238));
        txtHasilCari.setMargin(new Insets(12, 14, 12, 14));
        detailPanel.add(new JScrollPane(txtHasilCari), BorderLayout.CENTER);
        panel.add(detailPanel, BorderLayout.CENTER);

        // Bawah: Tombol Check-Out Merah
        btnCheckOut = new JButton("Selesai Bermain / Check-Out Sekarang");
        btnCheckOut.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCheckOut.setBackground(new Color(211, 47, 47));
        btnCheckOut.setForeground(Color.WHITE);
        btnCheckOut.setPreferredSize(new Dimension(200, 40));
        btnCheckOut.setEnabled(false);
        btnCheckOut.addActionListener(e -> aksiCheckOut());
        panel.add(btnCheckOut, BorderLayout.SOUTH);

        return panel;
    }

    // =========================================================
    // TAB 4: HASH TABLE & QUEUE
    // =========================================================
    private JPanel buatPanelStrukturData() {
        JPanel wrapper = new JPanel(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 0));
        panel.setBorder(new EmptyBorder(15, 18, 15, 18));

        // Panel Kiri: Slot Hash Table
        JPanel hashPanel = new JPanel(new BorderLayout());
        hashPanel.setBorder(BorderFactory.createTitledBorder("Slot Hash Table (Kapasitas 5 - Linear Probing)"));
        String[] kolHash = {"Indeks", "Kode Booking", "Nama Pemesan", "Board Game"};
        modelHash = new DefaultTableModel(kolHash, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tblHash = new JTable(modelHash);
        tblHash.setRowHeight(28);
        tblHash.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tblHash.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        hashPanel.add(new JScrollPane(tblHash), BorderLayout.CENTER);

        // Panel Kanan: Daftar Antrean Tunggu
        JPanel queuePanel = new JPanel(new BorderLayout());
        queuePanel.setBorder(BorderFactory.createTitledBorder("Daftar Antrean Tunggu (FIFO Queue)"));
        String[] kolQueue = {"Urutan", "Nama Pemesan", "Pilihan Game"};
        modelQueue = new DefaultTableModel(kolQueue, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tblQueue = new JTable(modelQueue);
        tblQueue.setRowHeight(28);
        tblQueue.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tblQueue.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        queuePanel.add(new JScrollPane(tblQueue), BorderLayout.CENTER);

        panel.add(hashPanel);
        panel.add(queuePanel);
        wrapper.add(panel, BorderLayout.CENTER);

        // Status bar bawah
        lblStatusStruktur = new JLabel("Status: 0 Booking Aktif, 0 Antrean Menunggu | Java Swing GUI (Nimbus)");
        lblStatusStruktur.setBorder(new EmptyBorder(6, 12, 6, 12));
        lblStatusStruktur.setFont(new Font("SansSerif", Font.PLAIN, 12));
        wrapper.add(lblStatusStruktur, BorderLayout.SOUTH);

        return wrapper;
    }

    // =========================================================
    // LOGIKA TRANSAKSI & STRUKTUR DATA
    // =========================================================
    private BoardGame cariGame(String kode) {
        for (BoardGame bg : katalogGame) {
            if (bg.kodeGame.equalsIgnoreCase(kode)) {
                return bg;
            }
        }
        return null;
    }

    private void aksiBuatReservasi() {
        String nama = txtNamaPemesan.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pemesan tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String pilihan = (String) cmbPilihGame.getSelectedItem();
        String kodeGame = pilihan.split(" - ")[0];
        BoardGame gameDipilih = cariGame(kodeGame);

        if (gameDipilih == null || gameDipilih.stok <= 0) {
            JOptionPane.showMessageDialog(this, "Stok board game " + gameDipilih.namaGame + " sedang habis!", "Gagal", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Jika meja penuh -> tawarkan masuk Waiting List Queue
        if (stokMeja <= 0) {
            int jawab = JOptionPane.showConfirmDialog(
                this,
                "Stok meja sedang PENUH (0 tersedia).\nApakah " + nama + " ingin masuk ke antrean Waiting List?",
                "Meja Penuh",
                JOptionPane.YES_NO_OPTION
            );
            if (jawab == JOptionPane.YES_OPTION) {
                waitingQueue.enqueue(nama, gameDipilih.kodeGame);
                txtLogReservasi.setText(
                    "=== MASUK ANTREAN WAITING LIST ===\n" +
                    "Nama Pemesan : " + nama + "\n" +
                    "Pilihan Game : " + gameDipilih.namaGame + " (" + gameDipilih.kodeGame + ")\n" +
                    "Urutan Queue : Ke-" + waitingQueue.getSize()
                );
                txtNamaPemesan.setText("");
                refreshSemuaTampilan();
            }
            return;
        }

        simpanTransaksi(nama, gameDipilih);
        txtNamaPemesan.setText("");
    }

    private void simpanTransaksi(String nama, BoardGame gameDipilih) {
        String kodeBooking = String.format("BK%02d", counterBooking++);
        stokMeja--;
        gameDipilih.stok--;

        int indeksAwal = bookingTable.hashFunction(kodeBooking);
        Reservation reservasiBaru = new Reservation(kodeBooking, nama, gameDipilih.kodeGame, gameDipilih.namaGame);
        bookingTable.insert(reservasiBaru);

        StringBuilder sb = new StringBuilder();
        sb.append("=== BUKTI RESERVASI BERHASIL ===\n");
        sb.append("Kode Booking : ").append(kodeBooking).append("\n");
        sb.append("Nama Pemesan : ").append(nama).append("\n");
        sb.append("Board Game   : ").append(gameDipilih.namaGame).append(" (").append(gameDipilih.kodeGame).append(")\n");
        sb.append("Hash Awal    : Indeks [").append(indeksAwal).append("]\n");
        sb.append("Sisa Meja    : ").append(stokMeja);

        txtLogReservasi.setText(sb.toString());
        refreshSemuaTampilan();
    }

    private void aksiCariBooking() {
        String kode = txtCariKode.getText().trim().toUpperCase();
        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kode booking terlebih dahulu!");
            return;
        }

        Reservation hasil = bookingTable.search(kode);
        if (hasil != null) {
            kodeAktifDitemukan = hasil.kodeBooking;
            btnCheckOut.setEnabled(true);
            txtHasilCari.setText(
                "DATA DITEMUKAN DI HASH TABLE:\n" +
                "------------------------------------\n" +
                "Kode Booking : " + hasil.kodeBooking + "\n" +
                "Nama Pemesan : " + hasil.namaPemesan + "\n" +
                "Board Game   : " + hasil.namaGame + " (" + hasil.kodeGame + ")\n" +
                "Status       : Sedang Bermain"
            );
        } else {
            kodeAktifDitemukan = null;
            btnCheckOut.setEnabled(false);
            txtHasilCari.setText("[Info] Data dengan kode booking '" + kode + "' tidak ditemukan.");
        }
    }

    private void aksiCheckOut() {
        if (kodeAktifDitemukan == null) return;

        Reservation selesai = bookingTable.delete(kodeAktifDitemukan);
        if (selesai != null) {
            stokMeja++;
            BoardGame gameDikembalikan = cariGame(selesai.kodeGame);
            if (gameDikembalikan != null) {
                gameDikembalikan.stok++;
            }

            String pesan = "Check-out atas nama " + selesai.namaPemesan + " (" + selesai.kodeBooking + ") berhasil!\n"
                         + "Stok meja (+1) dan stok " + selesai.namaGame + " (+1) telah dikembalikan.";

            // Otomatis proses antrean Queue jika ada
            if (!waitingQueue.isEmpty()) {
                WaitingNode antreanDepan = waitingQueue.peek();
                BoardGame gameAntrean = cariGame(antreanDepan.kodeGame);

                if (gameAntrean != null && gameAntrean.stok > 0) {
                    waitingQueue.dequeue();
                    simpanTransaksi(antreanDepan.namaPemesan, gameAntrean);
                    pesan += "\n\n[OTOMATIS DARI ANTREAN]\nPelanggan terdepan (" + antreanDepan.namaPemesan + ") langsung mendapatkan meja!";
                } else {
                    pesan += "\n\n[INFO ANTREAN]\nAntrean terdepan (" + antreanDepan.namaPemesan + ") tetap menunggu karena stok " + antreanDepan.kodeGame + " masih kosong.";
                }
            }

            JOptionPane.showMessageDialog(this, pesan, "Check-Out Berhasil", JOptionPane.INFORMATION_MESSAGE);
            kodeAktifDitemukan = null;
            btnCheckOut.setEnabled(false);
            txtHasilCari.setText("");
            txtCariKode.setText("");
            refreshSemuaTampilan();
        }
    }

    private void refreshSemuaTampilan() {
        lblStokMeja.setText("Sisa Stok Meja: " + stokMeja + " / 4");

        // Update Tabel Katalog
        modelKatalog.setRowCount(0);
        for (BoardGame bg : katalogGame) {
            modelKatalog.addRow(new Object[]{bg.kodeGame, bg.namaGame, bg.stok + " unit"});
        }

        // Update Tabel Hash Table
        modelHash.setRowCount(0);
        Reservation[] slots = bookingTable.getTable();
        for (int i = 0; i < bookingTable.getCapacity(); i++) {
            if (slots[i] != null) {
                modelHash.addRow(new Object[]{
                    "Indeks [" + i + "]",
                    slots[i].kodeBooking,
                    slots[i].namaPemesan,
                    slots[i].namaGame
                });
            } else {
                modelHash.addRow(new Object[]{"Indeks [" + i + "]", "[ KOSONG ]", "-", "-"});
            }
        }

        // Update Tabel Queue
        modelQueue.setRowCount(0);
        WaitingNode curr = waitingQueue.peek();
        int no = 1;
        while (curr != null) {
            modelQueue.addRow(new Object[]{no++, curr.namaPemesan, curr.kodeGame});
            curr = curr.next;
        }

        lblStatusStruktur.setText(
            "Status: " + bookingTable.getSize() + " Booking Aktif, " +
            waitingQueue.getSize() + " Antrean Menunggu | Java Swing GUI (Nimbus)"
        );
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new BoardGameCafeGUI().setVisible(true));
    }
}
