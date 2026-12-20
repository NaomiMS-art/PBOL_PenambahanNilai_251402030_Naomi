// Import Arrays biar isi array nilai bisa langsung ditampilin rapi sebagai teks
import java.util.Arrays;

// Class utama buat ngolah dan ngecek kelulusan nilai kuis Andi
public class Soal2RNM {
    // Batas minimal rata-rata supaya dianggap lulus
    private static final double KKM = 70.0;
    // Array buat nyimpen kumpulan nilai kuis milik objek ini
    private final int[] daftarNilai;

    // Constructor buat nerima array nilai kuis saat objek dibuat
    public Soal2RNM(int[] daftarNilai) {
        // Simpan array nilai ke atribut class
        this.daftarNilai = daftarNilai;
    }

    // Method tambahan buat nentuin predikat huruf berdasarkan rata-rata nilai
    public String tentukanPredikat(double rataRata) {
        // Kalau rata-rata 85 ke atas dapat predikat A
        if (rataRata >= 85) {
            // Kembalikan huruf A
            return "A";
        // Kalau rata-rata 75 sampai kurang dari 85 dapat B
        } else if (rataRata >= 75) {
            // Kembalikan huruf B
            return "B";
        // Kalau rata-rata 70 sampai kurang dari 75 dapat C
        } else if (rataRata >= KKM) {
            // Kembalikan huruf C
            return "C";
        // Kalau rata-rata 60 sampai kurang dari 70 dapat D
        } else if (rataRata >= 60) {
            // Kembalikan huruf D
            return "D";
        // Di bawah 60 dapat predikat E
        } else {
            // Kembalikan huruf E
            return "E";
        }
    }

    // Method buat ngitung rata-rata, nilai max/min, dan nentuin status lulus
    public void tampilkanEvaluasi() {
        // Mulai total skor dari 0 sebelum semua nilai dijumlahin
        int totalSkor = 0;
        // Ambil elemen pertama sebagai patokan awal nilai tertinggi
        int skorTertinggi = daftarNilai[0];
        // Ambil elemen pertama juga sebagai patokan awal nilai terendah
        int skorTerendah = daftarNilai[0];

        // Loop semua nilai di array buat ngitung total sekaligus cari max dan min
        for (int skor : daftarNilai) {
            // Tambahkan tiap nilai ke totalSkor
            totalSkor += skor;
            // Bandingkan buat ambil nilai yang paling besar sejauh ini
            skorTertinggi = Math.max(skorTertinggi, skor);
            // Bandingkan buat ambil nilai yang paling kecil sejauh ini
            skorTerendah = Math.min(skorTerendah, skor);
        }

        // Ubah totalSkor ke double biar pembagiannya gak dibulatkan ke bawah
        double rataRata = (double) totalSkor / daftarNilai.length;
        // Variabel buat nyimpen hasil akhir status kelulusan
        String statusKelulusan;

        // Cek apakah rata-rata sudah memenuhi batas KKM
        if (rataRata >= KKM) {
            // Kalau minimal 70 berarti lulus
            statusKelulusan = "Lulus";
        // Kalau rata-ratanya masih kurang dari 70
        } else {
            // Berarti harus ikut remedial
            statusKelulusan = "Remedial";
        }

        // Ambil predikat huruf dari method tentukanPredikat
        String predikat = tentukanPredikat(rataRata);

        // Cetak header laporan biar tampilan output lebih rapi
        System.out.println("=== EVALUASI NILAI KUIS ANDI ===");
        // Tampilkan seluruh daftar nilai kuis sebagai ringkasan data
        System.out.printf("%-15s: %s%n", "Daftar nilai", Arrays.toString(daftarNilai));
        // Tampilkan rata-rata dengan format kolom yang sejajar
        System.out.printf("%-15s: %s%n", "Rata-rata", rataRata);
        // Tampilkan nilai tertinggi yang didapat dari hasil loop
        System.out.printf("%-15s: %d%n", "Nilai tertinggi", skorTertinggi);
        // Tampilkan nilai terendah yang didapat dari hasil loop
        System.out.printf("%-15s: %d%n", "Nilai terendah", skorTerendah);
        // Tampilkan status lulus atau remedial
        System.out.printf("%-15s: %s%n", "Status", statusKelulusan);
        // Tampilkan predikat huruf sebagai info tambahan
        System.out.printf("%-15s: %s%n", "Predikat", predikat);
    }

    // Method main sebagai awal eksekusi program
    public static void main(String[] args) {
        // Simpan kelima nilai kuis Andi ke dalam array
        int[] nilaiKuisAndi = {70, 85, 90, 60, 75};
        // Buat objek Soal2RNM dengan data nilai kuis Andi
        Soal2RNM laporan = new Soal2RNM(nilaiKuisAndi);
        // Jalankan evaluasi dan tampilkan hasilnya ke layar
        laporan.tampilkanEvaluasi();
    }
}
