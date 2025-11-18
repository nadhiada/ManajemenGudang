import model.Gudang;
import model.Produk;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class GudangAppModern extends JFrame {
    private Gudang gudang;
    private DefaultTableModel tableModel;
    private JTable tabelProduk;
    private JTextField txtKode, txtNama, txtStok, txtCari;
    private JLabel lblStatistik;

    public GudangAppModern() {
        gudang = new Gudang("Gudang Utama");

        setTitle("✨ Manajemen Gudang - Modern Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 🎨 Warna Tema
        Color bgUtama = new Color(245, 247, 255);
        Color bgPanel = new Color(255, 255, 255);
        Color biru = new Color(87, 108, 188);
        Color hijau = new Color(76, 175, 80);
        Color merah = new Color(244, 67, 54);
        Color abu = new Color(240, 240, 240);

        // 🧭 Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(biru);
        JLabel lblJudul = new JLabel(" Dashboard Gudang", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);
        header.add(lblJudul, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // 🧩 Panel Tengah
        JPanel panelTengah = new JPanel(new BorderLayout(10, 10));
        panelTengah.setBorder(new EmptyBorder(10, 15, 10, 15));
        panelTengah.setBackground(bgUtama);

        // 🔹 Tabel Produk
        String[] kolom = {"Kode", "Nama Produk", "Stok"};
        tableModel = new DefaultTableModel(kolom, 0);
        tabelProduk = new JTable(tableModel);
        tabelProduk.setRowHeight(28);
        tabelProduk.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabelProduk.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabelProduk.getTableHeader().setBackground(new Color(220, 230, 250));
        JScrollPane scrollPane = new JScrollPane(tabelProduk);

        // 🔹 Panel Input
        JPanel panelInput = new JPanel(new GridLayout(2, 4, 10, 10));
        panelInput.setBackground(bgPanel);
        panelInput.setBorder(BorderFactory.createTitledBorder("Tambah Produk Baru"));
        txtKode = new JTextField();
        txtNama = new JTextField();
        txtStok = new JTextField();
        JButton btnTambah = buatTombol("Tambah", hijau, Color.WHITE);
        panelInput.add(new JLabel("Kode:"));
        panelInput.add(txtKode);
        panelInput.add(new JLabel("Nama:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Stok:"));
        panelInput.add(txtStok);
        panelInput.add(new JLabel(""));
        panelInput.add(btnTambah);

        // 🔹 Panel Tombol Aksi
        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelAksi.setBackground(bgUtama);
        JButton btnHapus = buatTombol("Hapus", merah, Color.WHITE);
        JButton btnUrutkan = buatTombol("Urutkan (Stok ↓)", biru, Color.WHITE);
        JButton btnRefresh = buatTombol("Refresh", abu, Color.BLACK);
        txtCari = new JTextField(12);
        JButton btnCari = buatTombol("Cari", biru, Color.WHITE);
        panelAksi.add(btnHapus);
        panelAksi.add(btnUrutkan);
        panelAksi.add(btnRefresh);
        panelAksi.add(new JLabel("Cari:"));
        panelAksi.add(txtCari);
        panelAksi.add(btnCari);

        // 🔹 Label Statistik
        lblStatistik = new JLabel("📊 Statistik", SwingConstants.CENTER);
        lblStatistik.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblStatistik.setForeground(biru);

        // Tambah semua panel
        panelTengah.add(panelInput, BorderLayout.NORTH);
        panelTengah.add(scrollPane, BorderLayout.CENTER);
        panelTengah.add(panelAksi, BorderLayout.SOUTH);
        add(panelTengah, BorderLayout.CENTER);
        add(lblStatistik, BorderLayout.SOUTH);

        // 🟢 Load data awal
        refreshTabel();

        // === EVENT LISTENER ===
        btnTambah.addActionListener(e -> {
            try {
                String kode = txtKode.getText().trim();
                String nama = txtNama.getText().trim();
                int stok = Integer.parseInt(txtStok.getText().trim());
                if (kode.isEmpty() || nama.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Kode dan nama wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                gudang.tambahProduk(new Produk(kode, nama, stok));
                refreshTabel();
                txtKode.setText(""); txtNama.setText(""); txtStok.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Stok harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnHapus.addActionListener(e -> {
            int baris = tabelProduk.getSelectedRow();
            if (baris >= 0) {
                String kode = (String) tableModel.getValueAt(baris, 0);
                gudang.hapusProduk(kode);
                refreshTabel();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih produk yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnUrutkan.addActionListener(e -> {
            gudang.urutkanBerdasarkanStok();
            refreshTabel();
        });

        btnCari.addActionListener((ActionEvent e) -> {
            String nama = txtCari.getText().trim();
            Produk hasil = gudang.cariProdukByNama(nama);
            if (hasil != null) {
                JOptionPane.showMessageDialog(this, "Ditemukan:\n" + hasil, "Hasil Pencarian", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Produk tidak ditemukan.", "Hasil Pencarian", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnRefresh.addActionListener(e -> refreshTabel());
    }

    private JButton buatTombol(String teks, Color bg, Color fg) {
        JButton btn = new JButton(teks);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(130, 30));
        btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return btn;
    }

    private void refreshTabel() {
        tableModel.setRowCount(0);
        for (Produk p : gudang.getDaftarProduk()) {
            tableModel.addRow(new Object[]{p.getKodeProduk(), p.getNamaProduk(), p.getStok()});
        }
        lblStatistik.setText(" Total Produk: " + gudang.getJumlahProduk() + " | Total Stok: " + gudang.getTotalStok());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GudangAppModern().setVisible(true));
    }
}
