package minimarket.ui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import minimarket.dao.ProdukDao;
import minimarket.dao.TransaksiDao;
import minimarket.model.KeranjangItem;
import minimarket.model.Produk;
import minimarket.model.ProdukBuilder;
import minimarket.util.ValidasiException;

public class MainFrame extends JFrame {
    // DAO
    private ProdukDao produkDao = new ProdukDao();
    private TransaksiDao transaksiDao = new TransaksiDao();

    // Komponen Kasir
    private JComboBox<String> cbProdukKasir;
    private JTextField txtQty, txtBayar;
    private JLabel lblTotal;
    private JTable tblKeranjang;
    private DefaultTableModel modelKeranjang;
    private List<Produk> listProdukDB;
    private List<KeranjangItem> listKeranjang = new ArrayList<>();
    private double totalBelanja = 0;

    // Komponen CRUD Produk
    private JTextField txtKode, txtNama, txtHarga, txtStok;
    private JComboBox<String> cbKategori;
    private JTable tblProduk;
    private DefaultTableModel modelProduk;

    public MainFrame() {
        setTitle("Sistem Kasir Minimarket (OOP Project)");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabPane = new JTabbedPane();
        tabPane.addTab("Kasir (Point of Sale)", createPanelKasir());
        tabPane.addTab("Manajemen Produk (CRUD)", createPanelProduk());

        add(tabPane);
        loadDataProduk(); // Load awal
    }

    // --- PANEL 1: KASIR ---
    private JPanel createPanelKasir() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Input Bagian Atas
        JPanel pnlInput = new JPanel(new GridLayout(2, 3, 10, 10));
        cbProdukKasir = new JComboBox<>();
        txtQty = new JTextField();
        JButton btnTambah = new JButton("Tambah ke Keranjang");

        pnlInput.add(new JLabel("Pilih Produk:"));
        pnlInput.add(new JLabel("Jumlah Beli:"));
        pnlInput.add(new JLabel("")); // Spacer
        pnlInput.add(cbProdukKasir);
        pnlInput.add(txtQty);
        pnlInput.add(btnTambah);

        // Tabel Keranjang
        String[] col = {"Nama Barang", "Harga", "Qty", "Subtotal (Diskon)"};
        modelKeranjang = new DefaultTableModel(col, 0);
        tblKeranjang = new JTable(modelKeranjang);

        // Bagian Bawah (Pembayaran)
        JPanel pnlBayar = new JPanel(new GridLayout(3, 2, 10, 10));
        lblTotal = new JLabel("Total: Rp 0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 20));
        txtBayar = new JTextField();
        JButton btnBayar = new JButton("PROSES TRANSAKSI");
        btnBayar.setBackground(Color.GREEN);

        pnlBayar.add(lblTotal);
        pnlBayar.add(new JLabel("Bayar:"));
        pnlBayar.add(new JLabel("")); // Spacer
        pnlBayar.add(txtBayar);
        pnlBayar.add(new JLabel("")); // Spacer
        pnlBayar.add(btnBayar);

        panel.add(pnlInput, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblKeranjang), BorderLayout.CENTER);
        panel.add(pnlBayar, BorderLayout.SOUTH);

        // Logic Tambah
        btnTambah.addActionListener(e -> tambahKeKeranjang());
        // Logic Bayar
        btnBayar.addActionListener(e -> prosesBayar());

        return panel;
    }

    // --- PANEL 2: CRUD PRODUK ---
    private JPanel createPanelProduk() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        
        // Form Input
        JPanel pnlForm = new JPanel(new GridLayout(6, 2, 5, 5));
        txtKode = new JTextField();
        txtNama = new JTextField();
        txtHarga = new JTextField();
        txtStok = new JTextField();
        String[] kat = {"Makanan", "Minuman", "Umum"};
        cbKategori = new JComboBox<>(kat);
        JButton btnSimpan = new JButton("Simpan Produk Baru");
        JButton btnRefresh = new JButton("Refresh Data");

        pnlForm.add(new JLabel("Kode Barang:")); pnlForm.add(txtKode);
        pnlForm.add(new JLabel("Nama Barang:")); pnlForm.add(txtNama);
        pnlForm.add(new JLabel("Harga:")); pnlForm.add(txtHarga);
        pnlForm.add(new JLabel("Stok:")); pnlForm.add(txtStok);
        pnlForm.add(new JLabel("Kategori:")); pnlForm.add(cbKategori);
        pnlForm.add(btnRefresh); pnlForm.add(btnSimpan);

        // Tabel Produk
        String[] col = {"ID", "Kode", "Nama", "Harga", "Stok", "Kategori"};
        modelProduk = new DefaultTableModel(col, 0);
        tblProduk = new JTable(modelProduk);

        panel.add(pnlForm, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblProduk), BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanProduk());
        btnRefresh.addActionListener(e -> loadDataProduk());

        return panel;
    }

    // --- LOGIC METHODS ---

    private void loadDataProduk() {
        // Bersihkan data
        cbProdukKasir.removeAllItems();
        modelProduk.setRowCount(0);
        
        listProdukDB = produkDao.getAll();
        for (Produk p : listProdukDB) {
            // Isi Combo Kasir
            cbProdukKasir.addItem(p.getKode() + " - " + p.getNama() + " (Stok: " + p.getStok() + ")");
            
            // Isi Tabel CRUD
            modelProduk.addRow(new Object[]{
                p.getId(), p.getKode(), p.getNama(), p.getHarga(), p.getStok(), p.getKategori()
            });
        }
    }

    private void tambahKeKeranjang() {
        try {
            int idx = cbProdukKasir.getSelectedIndex();
            if (idx == -1) throw new ValidasiException("Pilih produk dulu!");

            String qtyStr = txtQty.getText();
            if (qtyStr.isEmpty() || !qtyStr.matches("\\d+")) 
                throw new ValidasiException("Jumlah beli harus angka!");

            int qty = Integer.parseInt(qtyStr);
            if (qty <= 0) throw new ValidasiException("Jumlah minimal 1!");

            Produk selected = listProdukDB.get(idx);
            
            // Validasi Stok
            if (qty > selected.getStok()) 
                throw new ValidasiException("Stok tidak cukup! Sisa: " + selected.getStok());

            // Buat Item Keranjang
            KeranjangItem item = new KeranjangItem(selected, qty);
            listKeranjang.add(item);
            
            // Update UI
            modelKeranjang.addRow(new Object[]{
                selected.getNama(), selected.getHarga(), qty, item.getSubtotal()
            });
            
            totalBelanja += item.getSubtotal();
            lblTotal.setText("Total: Rp " + String.format("%.0f", totalBelanja));
            txtQty.setText("");

        } catch (ValidasiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void prosesBayar() {
        try {
            if (listKeranjang.isEmpty()) throw new ValidasiException("Keranjang kosong!");
            
            String bayarStr = txtBayar.getText();
            if (bayarStr.isEmpty()) throw new ValidasiException("Masukkan uang bayar!");
            
            double bayar = Double.parseDouble(bayarStr);
            if (bayar < totalBelanja) throw new ValidasiException("Uang kurang!");

            double kembali = bayar - totalBelanja;

            // Simpan ke Database via DAO
            boolean sukses = transaksiDao.simpanTransaksi(listKeranjang, totalBelanja, bayar, kembali);
            
            if (sukses) {
                JOptionPane.showMessageDialog(this, 
                    "Transaksi Berhasil!\nKembali: Rp " + String.format("%.0f", kembali));
                
                // Reset Kasir
                modelKeranjang.setRowCount(0);
                listKeranjang.clear();
                totalBelanja = 0;
                lblTotal.setText("Total: Rp 0");
                txtBayar.setText("");
                loadDataProduk(); // Refresh stok di combo box
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi ke DB.");
            }

        } catch (ValidasiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Format uang salah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simpanProduk() {
        try {
            // Menggunakan BUILDER PATTERN
            Produk p = new ProdukBuilder()
                    .setKode(txtKode.getText())
                    .setNama(txtNama.getText())
                    .setHarga(Double.parseDouble(txtHarga.getText()))
                    .setStok(Integer.parseInt(txtStok.getText()))
                    .setKategori((String) cbKategori.getSelectedItem())
                    .build();
            
            produkDao.save(p);
            JOptionPane.showMessageDialog(this, "Produk tersimpan!");
            loadDataProduk();
            
            // Reset form
            txtKode.setText(""); txtNama.setText(""); 
            txtHarga.setText(""); txtStok.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error Input: " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}