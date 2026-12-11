public class TokoBuku {
    public static void main(String[] args) {
        // Percobaan menghapus super(judul, penulis, harga); di constructor BukuDigital:
        // BukuDigital.java:4: error: constructor Buku in class Buku cannot be applied to given types;
        //     public BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        //                                                                                  ^
        //   required: String,String,int
        //   found:    no arguments
        //   reason: actual and formal argument lists differ in length

        BukuCetak buku1 = new BukuCetak("Pemrograman Java", "John Doe", 120000, 750);
        BukuCetak buku2 = new BukuCetak("Algoritma Dasar", "Jane Smith", 95000, 400);
        BukuDigital buku3 = new BukuDigital("Belajar OOP", "Ani Wijaya", 80000, 12.5);

        System.out.println("=============== KERANJANG ===============");
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();
        System.out.println("-----------------------------------------");

        int totalBayar = buku1.hargaAkhir() + buku2.hargaAkhir() + buku3.hargaAkhir();
        System.out.println("Total bayar   : " + Buku.formatRupiah(totalBayar));
    }
}
