package minimarket.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import minimarket.config.Database;
import minimarket.model.Produk;
import minimarket.model.ProdukBuilder;

public class ProdukDao {
    private Connection conn = Database.getConnection();

    // READ
    public List<Produk> getAll() {
        List<Produk> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM produk");
            while (rs.next()) {
                // Menggunakan BUILDER PATTERN
                Produk p = new ProdukBuilder()
                        .setId(rs.getInt("id"))
                        .setKode(rs.getString("kode_barang"))
                        .setNama(rs.getString("nama"))
                        .setHarga(rs.getDouble("harga"))
                        .setStok(rs.getInt("stok"))
                        .setKategori(rs.getString("kategori"))
                        .build();
                list.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    // CREATE
    public void save(Produk p) {
        try {
            String sql = "INSERT INTO produk (kode_barang, nama, harga, stok, kategori) VALUES (?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getKode());
            ps.setString(2, p.getNama());
            ps.setDouble(3, p.getHarga());
            ps.setInt(4, p.getStok());
            ps.setString(5, p.getKategori());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // UPDATE STOK (Dipanggil saat transaksi)
    public void kurangiStok(int id, int jumlah) {
        try {
            String sql = "UPDATE produk SET stok = stok - ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, jumlah);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // DELETE
    public void delete(int id) {
        try {
            String sql = "DELETE FROM produk WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}