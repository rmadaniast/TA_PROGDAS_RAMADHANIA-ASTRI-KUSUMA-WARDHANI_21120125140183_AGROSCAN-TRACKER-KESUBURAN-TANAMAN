public class TanamanBungaa extends Tanaman {
    public TanamanBungaa(String nama, String jenis, int usia, double tinggi, String pupuk, String saran) {
        super(nama, jenis, usia, tinggi, pupuk, saran);
    }
    @Override
    public String tampilkanInfo() {
        return "TanamanBunga: " + getNama() + ", Pupuk: " + getPupukCocok();
    }
}
