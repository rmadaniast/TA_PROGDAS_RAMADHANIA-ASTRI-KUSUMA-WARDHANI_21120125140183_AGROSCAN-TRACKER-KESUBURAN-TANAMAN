import java.util.Stack;

// Modul 5-6: OOP dengan Encapsulation, Inheritance, Polymorphism
public abstract class Tanaman {
    private String nama;  // Encapsulation
    private String jenis;
    private int usia;  // Bulan
    private double tinggi;  // cm
    private String pupukCocok;
    private String saranPerawatan;
    private Stack<String> historyPertumbuhan = new Stack<>();  // Modul 7: Stack untuk history

    public Tanaman(String nama, String jenis, int usia, double tinggi, String pupukCocok, String saranPerawatan) {
        this.nama = nama;
        this.jenis = jenis;
        this.usia = usia;
        this.tinggi = tinggi;
        this.pupukCocok = pupukCocok;
        this.saranPerawatan = saranPerawatan;
    }

    // Setter/Getter (Modul 6)
    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
        historyPertumbuhan.push("Tinggi diperbarui: " + tinggi + " cm");  // Push ke stack
    }

    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public int getUsia() { return usia; }
    public double getTinggi() { return tinggi; }
    public String getPupukCocok() { return pupukCocok; }
    public String getSaranPerawatan() { return saranPerawatan; }
    public Stack<String> getHistory() { return historyPertumbuhan; }

    // Polymorphism: Method abstrak
    public abstract String tampilkanInfo();

    // Method untuk rekomendasi penyiraman (sesuai jenis/suhu simulasi)
    public String rekomendasiPenyiraman() {
        if (jenis.contains("Sukulen")) return "Siram 1-2 kali seminggu, hindari kelembaban tinggi.";
        else if (jenis.contains("Daun")) return "Siram setiap 2 hari, jaga kelembaban.";
        else return "Siram harian pagi/sore, sesuai suhu (panas: lebih sering).";
    }
}

// Inheritance (Modul 5)
class TanamanBuah extends Tanaman {
    public TanamanBuah(String nama, String jenis, int usia, double tinggi, String pupukCocok, String saranPerawatan) {
        super(nama, jenis, usia, tinggi, pupukCocok, saranPerawatan);
    }

    // Polymorphism override
    @Override
    public String tampilkanInfo() {
        return "Tanaman Buah: " + getNama() + " - Tinggi: " + getTinggi() + " cm, Pupuk: " + getPupukCocok() + ", Saran: " + getSaranPerawatan();
    }
}

class TanamanDaun extends Tanaman {
    public TanamanDaun(String nama, String jenis, int usia, double tinggi, String pupukCocok, String saranPerawatan) {
        super(nama, jenis, usia, tinggi, pupukCocok, saranPerawatan);
    }

    @Override
    public String tampilkanInfo() {
        return "Tanaman Daun: " + getNama() + " - Tinggi: " + getTinggi() + " cm, Pupuk: " + getPupukCocok() + ", Saran: " + getSaranPerawatan();
    }
}