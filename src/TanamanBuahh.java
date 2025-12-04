public class TanamanBuahh extends Tanaman {
    public TanamanBuahh(String nama, String jenis, int usia, double tinggi, String pupuk, String saran) {
        super(nama, jenis, usia, tinggi, pupuk, saran);
    }
    @Override
    public String tampilkanInfo() {
        return "TanamanBuah: " + getNama() + ", Pupuk: " + getPupukCocok();
    }
}
