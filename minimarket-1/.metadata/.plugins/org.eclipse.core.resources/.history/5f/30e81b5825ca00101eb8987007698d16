package minimarket.dao;

import java.sql.*;
import java.util.List;
import minimarket.config.Database;
import minimarket.model.KeranjangItem;

public class TransaksiDao {
    private Connection conn = Database.getConnection();

    public boolean simpanTransaksi(List<KeranjangItem> keranjang, double total, double bayar, double kembali) {
        try {
            conn.setAutoCommit(false); // Transaction Management

            // 1. Simpan Header Transaksi
            String sqlHead = "INSERT INTO transaksi (total_harga, bayar, kembali) VALUES (?,?,?)";
            PreparedStatement psHead = conn.prepareStatement(sqlHead, Statement.RETURN_GENERATED_KEYS);
            psHead.setDouble(1, total);
            psHead.setDouble(2, bayar);
            psHead.setDouble(3, kembali);
            psHead.executeUpdate();

            ResultSet rsKey = psHead.getGeneratedKeys();
            int transId = 0;
            if (rsKey.next()) transId = rsKey.getInt(1);

            // 2. Simpan Detail & Update Stok
            String sqlDet = "INSERT INTO detail_transaksi (transaksi_id, produk_id, jumlah, subtotal) VALUES (?,?,?,?)";
            PreparedStatement psDet = conn.prepareStatement(sqlDet);
            
            ProdukDao produkDao = new ProdukDao();

            for (KeranjangItem item : keranjang) {
                psDet.setInt(1, transId);
                psDet.setInt(2, item.getProduk().getId());
                psDet.setInt(3, item.getJumlah());
                psDet.setDouble(4, item.getSubtotal());
                psDet.addBatch();
                
                // Update stok real-time
                produkDao.kurangiStok(item.getProduk().getId(), item.getJumlah());
            }
            psDet.executeBatch();

            conn.commit(); // Commit semua perubahan
            return true;

        } catch (Exception e) {
            try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return false;
        } finally {
            try { conn.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}