package minimarket.model;

/**
 * IMPLEMENTASI INHERITANCE & POLYMORPHISM
 * Class turunan dari Produk yang mengimplementasikan Diskon.
 */
public class ProdukMakanan extends Produk implements Diskonable {

    public ProdukMakanan(int id, String kode, String nama, double harga, int stok) {
        super(id, kode, nama, harga, stok, "Makanan");
    }

    @Override
    public double hitungDiskon(double harga, int jumlah) {
        // Contoh Polymorphism: Makanan diskon 10% jika beli lebih dari 5
        if (jumlah > 5) {
            return (harga * jumlah) * 0.10;
        }
        return 0;
    }
    
    @Override
    public String getInfo() {
        return "[MAKANAN] " + super.getInfo();
    }
}