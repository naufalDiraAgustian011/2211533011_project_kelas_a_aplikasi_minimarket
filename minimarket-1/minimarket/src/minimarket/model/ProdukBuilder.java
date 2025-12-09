package minimarket.model;

/**
 * IMPLEMENTASI BUILDER PATTERN
 * Mempermudah pembuatan objek Produk yang kompleks.
 */
public class ProdukBuilder {
    private int id;
    private String kode;
    private String nama;
    private double harga;
    private int stok;
    private String kategori = "Umum"; // Default

    public ProdukBuilder setId(int id) { this.id = id; return this; }
    public ProdukBuilder setKode(String kode) { this.kode = kode; return this; }
    public ProdukBuilder setNama(String nama) { this.nama = nama; return this; }
    public ProdukBuilder setHarga(double harga) { this.harga = harga; return this; }
    public ProdukBuilder setStok(int stok) { this.stok = stok; return this; }
    public ProdukBuilder setKategori(String kategori) { this.kategori = kategori; return this; }

    public Produk build() {
        // Logika sederhana untuk menentukan tipe objek (bisa dikembangkan)
        if ("Makanan".equalsIgnoreCase(kategori)) {
            return new ProdukMakanan(id, kode, nama, harga, stok);
        }
        return new Produk(id, kode, nama, harga, stok, kategori);
    }
}