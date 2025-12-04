import java.util.ArrayList;

public class TanamanData {
    private ArrayList<Tanaman> daftarTanaman = new ArrayList<>();

    public TanamanData() {
        // Modul 1: Array (ArrayList) untuk menyimpan data
        // Menambahkan semua 30 sampel tanaman berdasarkan data yang Anda berikan
        daftarTanaman.add(new TanamanBungaa("Mawar Merah", "Bunga Hias", 18, 75, "NPK Seimbang (16-16-16)", "Pemangkasan rutin setelah berbunga."));
        daftarTanaman.add(new TanamanSayurr("Cabai Rawit", "Sayuran/Buah", 4, 50, "Pupuk Kalium Tinggi (NPK 10-10-20)", "Pastikan drainase baik, hindari genangan air."));
        daftarTanaman.add(new TanamanSayurr("Padi IR64", "Serealia", 2, 30, "Urea/Pupuk Nitrogen Tinggi", "Pengairan teratur, kontrol hama wereng."));
        daftarTanaman.add(new TanamanBungaa("Anggrek Bulan", "Bunga Hias", 60, 45, "Pupuk Khusus Anggrek (Seimbang atau Pembungaan)", "Kelembaban tinggi, cahaya tidak langsung."));
        daftarTanaman.add(new TanamanBungaa("Kaktus Ekor Tikus", "Sukulen", 36, 20, "Pupuk Khusus Sukulen/Rendah Nitrogen", "Siram jarang, media tanam sangat porous."));
        daftarTanaman.add(new TanamanBuahh("Tomat Ceri", "Sayuran/Buah", 3, 65, "Pupuk Fosfor & Kalium Tinggi (NPK 15-20-25)", "Beri penyangga/ajir, buang tunas air."));
        daftarTanaman.add(new TanamanBuahh("Mangga Arumanis", "Buah-buahan", 120, 300, "NPK Buah (Kandungan K tinggi)", "Lakukan penjarangan buah untuk kualitas."));
        daftarTanaman.add(new TanamanSayurr("Bayam Hijau", "Sayuran Daun", 5, 15, "Urea/Pupuk Nitrogen Tinggi", "Panen cepat, jangan sampai berbunga."));
        daftarTanaman.add(new TanamanSayurr("Monstera Deliciosa", "Tanaman Daun", 24, 120, "Pupuk Daun (Kandungan N tinggi)", "Bersihkan daun, beri penyangga (turus)."));
        daftarTanaman.add(new TanamanSayurr("Sirih Gading", "Tanaman Rambat", 10, 150, "NPK Seimbang Cair", "Potong ujung batang untuk percabangan."));
        daftarTanaman.add(new TanamanBuahh("Kelapa Sawit", "Perkebunan", 84, 450, "Pupuk Keseimbangan Khusus Sawit (Mg, K)", "Pemupukan tepat waktu dan dosis."));
        daftarTanaman.add(new TanamanBuahh("Semangka", "Buah-buahan", 2, 40, "Pupuk Kalium Tinggi (Saat pembentukan buah)", "Jaga kelembaban tanah, hindari menyiram daun."));
        daftarTanaman.add(new TanamanBungaa("Bunga Matahari", "Bunga Hias", 1, 100, "NPK Seimbang", "Butuh sinar matahari penuh sepanjang hari."));
        daftarTanaman.add(new TanamanSayurr("Lidah Mertua", "Tanaman Daun", 15, 60, "Pupuk Rendah Dosis (Jarang)", "Toleransi kekeringan, jangan terlalu sering disiram."));
        daftarTanaman.add(new TanamanBuahh("Kopi Arabika", "Perkebunan", 36, 150, "NPK Kopi (Mg dan K cukup)", "Pemangkasan bentuk dan pemeliharaan naungan."));
        daftarTanaman.add(new TanamanSayurr("Kacang Panjang", "Sayuran", 1, 80, "Pupuk Fosfor (NPK 15-20-15)", "Beri ajir/rambatan yang kuat."));
        daftarTanaman.add(new TanamanSayurr("Bonsai Ficus", "Tanaman Hias", 120, 50, "Pupuk Cair Khusus Bonsai", "Penyiraman dan pemangkasan akar/ranting teratur."));
        daftarTanaman.add(new TanamanSayurr("Terong Ungu", "Sayuran/Buah", 4, 70, "NPK Seimbang", "Jaga kebersihan dari gulma di sekitar batang."));
        daftarTanaman.add(new TanamanSayurr("Jahe Merah", "Rempah", 8, 45, "Pupuk Organik & Kalium Tinggi", "Tanam di media yang gembur dan berserat."));
        daftarTanaman.add(new TanamanBuahh("Sukulen Echeveria", "Sukulen", 12, 10, "Pupuk Khusus Sukulen/Rendah Nitrogen", "Beri banyak cahaya matahari langsung."));
        daftarTanaman.add(new TanamanBuahh("Pepaya California", "Buah-buahan", 18, 180, "Pupuk Kalium dan Boron", "Lakukan penyiangan gulma."));
        daftarTanaman.add(new TanamanSayurr("Selada Air", "Sayuran Daun", 5, 20, "Pupuk Nitrogen (Hydroponik: Nutrisi AB Mix)", "Butuh air mengalir atau media yang sangat basah."));
        daftarTanaman.add(new TanamanSayurr("Bawang Merah", "Umbi", 2, 35, "NPK Seimbang (Fosfor saat pembentukan umbi)", "Tanah gembur, siram di pagi hari."));
        daftarTanaman.add(new TanamanBungaa("Jati Emas", "Kayu/Hutan", 60, 500, "NPK Seimbang untuk Kayu", "Pemangkasan cabang yang tidak diinginkan."));
        daftarTanaman.add(new TanamanBungaa("Philodendron Melano", "Tanaman Daun", 16, 90, "Pupuk Daun (N tinggi)", "Jaga kelembaban udara sekitar daun."));
        daftarTanaman.add(new TanamanSayurr("Kentang", "Umbi", 3, 40, "Pupuk Fosfor dan Kalium Tinggi", "Lakukan pembumbunan (menutup pangkal batang)."));
        daftarTanaman.add(new TanamanSayurr("Puring (Codiaeum)", "Tanaman Hias Daun", 24, 80, "NPK Seimbang", "Butuh sinar matahari penuh untuk warna maksimal."));
        daftarTanaman.add(new TanamanBuahh("Stroberi", "Buah-buahan", 10, 25, "Pupuk Fosfor & Kalium Tinggi (saat pembungaan/buah)", "Jaga agar buah tidak menyentuh tanah."));
        daftarTanaman.add(new TanamanBungaa("Rosemary", "Herbal", 14, 30, "Pupuk Organik Rendah Dosis", "Tidak suka terlalu basah, butuh sinar matahari."));
        daftarTanaman.add(new TanamanBungaa("Melati Putih", "Bunga Hias", 18, 100, "Pupuk Fosfor Tinggi untuk merangsang bunga", "Pemangkasan untuk merangsang tunas baru."));
    }

    public ArrayList<Tanaman> getDaftarTanaman() {
        return daftarTanaman;
    }

    public Tanaman cariTanaman(String nama) {
        // Modul 3: Perulangan untuk pencarian
        for (Tanaman t : daftarTanaman) {
            if (t.getNama().equalsIgnoreCase(nama)) {
                return t;
            }
        }
        return null;
    }
}