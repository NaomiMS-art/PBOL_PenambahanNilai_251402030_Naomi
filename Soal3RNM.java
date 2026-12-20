// Import DecimalFormat buat ngatur format angka pakai pemisah ribuan
import java.text.DecimalFormat;
// Import DecimalFormatSymbols biar pemisah ribuannya pasti pakai titik
import java.text.DecimalFormatSymbols;

// Class utama buat program penghitung tarif parkir kampus Pak Joko
public class Soal3RNM {
    // Tarif dasar untuk jam pertama parkir
    private static final int TARIF_JAM_AWAL = 3000;
    // Tarif tambahan buat tiap jam setelah jam pertama
    private static final int TARIF_PER_JAM_LANJUTAN = 2000;
    // Batas maksimal biaya parkir per hari supaya gak bablas
    private static final int BATAS_TARIF_HARIAN = 15000;

    // Method bantu buat ubah nominal angka jadi format Rupiah dengan titik ribuan
    public static String formatRupiah(int nominal) {
        // Buat objek simbol sendiri biar pemisah ribuan gak berubah di device lain
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        // Set titik sebagai pemisah ribuan sesuai standar penulisan Rupiah
        simbol.setGroupingSeparator('.');
        // Siapkan pola format ribuan tanpa angka desimal
        DecimalFormat formatter = new DecimalFormat("#,###", simbol);
        // Gabungkan teks Rp di depan angka yang sudah rapi
        return "Rp" + formatter.format(nominal);
    }

    // Method buat nampilin info tarif parkir di bagian atas output
    public static void tampilkanInfoTarif() {
        // Cetak header program parkir kampus
        System.out.println("=== PARKIR KAMPUS PAK JOKO ===");
        // Tampilkan ringkasan aturan tarif supaya jelas sebelum rincian biaya muncul
        System.out.println("Tarif : Jam ke-1 " + formatRupiah(TARIF_JAM_AWAL) + " | +Jam " + formatRupiah(TARIF_PER_JAM_LANJUTAN) + " | Maks " + formatRupiah(BATAS_TARIF_HARIAN));
        // Cetak garis pemisah antara info tarif dan daftar motor
        System.out.println("--------------------------------------------------");
    }

    // Method buat ngitung biaya parkir berdasarkan lama jam yang dikirim
    public static int hitungBiaya(int jam) {
        // Kalau jam 0 atau minus berarti gak parkir, jadi biayanya 0
        if (jam <= 0) {
            // Langsung balikin 0 biar gak lanjut ke rumus
            return 0;
        // Kalau cuma parkir 1 jam, cukup bayar tarif jam awal
        } else if (jam == 1) {
            // Kembalikan tarif jam pertama
            return TARIF_JAM_AWAL;
        // Kalau parkirnya lebih dari 1 jam
        } else {
            // Hitung tarif jam pertama ditambah sisa jam dikali tarif lanjutan
            int biayaNormal = TARIF_JAM_AWAL + ((jam - 1) * TARIF_PER_JAM_LANJUTAN);
            // Pakai Math.min biar biayanya otomatis kepotong kalau lewat 15 ribu
            return Math.min(biayaNormal, BATAS_TARIF_HARIAN);
        }
    }

    // Method main sebagai titik awal program dijalankan
    public static void main(String[] args) {
        // Tampilkan informasi tarif parkir di awal
        tampilkanInfoTarif();

        // Simpan lama parkir ketiga motor di array biar gampang diproses pakai loop
        int[] durasiParkir = {1, 4, 10};
        // Siapkan variabel total pendapatan mulai dari 0
        int akumulasiPendapatan = 0;
        // Penomoran motor dimulai dari 1 buat tampilan output
        int nomorMotor = 1;

        // Telusuri tiap lama parkir supaya hitungBiaya dipanggil berulang tanpa copy-paste
        for (int jam : durasiParkir) {
            // Panggil method hitungBiaya buat dapet tarif motor ini
            int tarifMotor = hitungBiaya(jam);
            // Jumlahkan tarif motor ke total pendapatan keseluruhan
            akumulasiPendapatan += tarifMotor;
            // Susun teks label motor beserta lama parkirnya biar rapi pas dicetak
            String labelMotor = "Motor " + nomorMotor + " (" + jam + " jam)";
            // Cetak biaya parkir motor pakai format Rupiah dan titik dua sejajar
            System.out.printf("%-16s : %s%n", labelMotor, formatRupiah(tarifMotor));
            // Naikkan nomor motor buat iterasi selanjutnya
            nomorMotor++;
        }

        // Cetak garis pemisah sebelum total pendapatan
        System.out.println("--------------------------------------------------");
        // Tampilkan total pendapatan dari seluruh motor pakai format Rupiah
        System.out.printf("%-16s : %s%n", "Total pendapatan", formatRupiah(akumulasiPendapatan));
    }
}
