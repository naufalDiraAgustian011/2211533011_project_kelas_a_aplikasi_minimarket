package minimarket.model;

/**
 * IMPLEMENTASI ENCAPSULATION (Private fields, Getters/Setters)
 * Parent Class.
 */
public class Produk {
    private int id;
    private String kode;
    private String nama;
    private double harga;
    private int stok;
    private String kategori;

    public Produk(int id, String kode, String nama, double harga, int stok, String kategori) {
        this.id = id;
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
        this.kategori = kategori;
    }

    // Getter Setter (Encapsulation)
    public int getId() { return id; }
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }
    public String getKategori() { return kategori; }
    
    public void setStok(int stok) { this.stok = stok; }
    
    // Method umum (bisa di-override)
    public String getInfo() {
        return nama + " - Rp " + harga;
    }
}