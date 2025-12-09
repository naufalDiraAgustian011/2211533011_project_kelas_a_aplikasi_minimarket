package minimarket.model;

/**
 * Helper Class untuk menampung item di tabel kasir sementara.
 */
public class KeranjangItem {
    private Produk produk;
    private int jumlah;
    private double subtotal;

    public KeranjangItem(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
        
        // Cek diskon polymorphism
        double diskon = 0;
        if (produk instanceof Diskonable) {
            diskon = ((Diskonable) produk).hitungDiskon(produk.getHarga(), jumlah);
        }
        
        this.subtotal = (produk.getHarga() * jumlah) - diskon;
    }

    public Produk getProduk() { return produk; }
    public int getJumlah() { return jumlah; }
    public double getSubtotal() { return subtotal; }
}