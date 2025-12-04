public class TanamanSayurr extends Tanaman {
    public TanamanSayurr(String nama, String jenis, int usia, double tinggi, String pupuk, String saran) {
        super(nama, jenis, usia, tinggi, pupuk, saran);
    }
    @Override
    public String tampilkanInfo() {
        return "Tanaman Sayur: " + getNama() + ", Pupuk: " + getPupukCocok();
    }
}
