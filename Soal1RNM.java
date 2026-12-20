// Import DecimalFormat buat ngatur format angka pakai pemisah ribuan
import java.text.DecimalFormat;
// Import DecimalFormatSymbols biar pemisah ribuannya pasti pakai titik
import java.text.DecimalFormatSymbols;
// Import Scanner biar program bisa baca input user dari keyboard
import java.util.Scanner;

// Class utama buat program kasir Warung Kopi Bu Sari
public class Soal1RNM {
    // Simpan harga kopi jadi konstanta biar gak hardcode di rumus
    private static final int TARIF_KOPI = 5000;
    // Simpan harga teh jadi konstanta supaya gampang diubah kalau harga naik
    private static final int TARIF_TEH = 3000;
    // Batas minimal belanja supaya pembeli bisa dapat diskon
    private static final int MINIMAL_DISKON = 50000;
    // Persentase diskon 10% dalam bentuk desimal buat perhitungan
    private static final double PERSENTASE_DISKON = 0.10;

    // Variabel buat nyimpen jumlah gelas kopi yang dipesan
    private int pesananKopi;
    // Variabel buat nyimpen jumlah gelas teh yang dipesan
    private int pesananTeh;

    // Constructor buat masukin jumlah pesanan kopi dan teh ke objek transaksi
    public Soal1RNM(int pesananKopi, int pesananTeh) {
        // Isi atribut pesananKopi pakai nilai dari parameter
        this.pesananKopi = pesananKopi;
        // Isi atribut pesananTeh pakai nilai dari parameter
        this.pesananTeh = pesananTeh;
    }

    // Method bantu buat ubah angka jadi format Rupiah yang ada titik ribuannya
    public static String formatRupiah(int nominal) {
        // Buat aturan simbol angka sendiri biar gak tergantung setting bahasa laptop
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        // Set pemisah ribuan jadi titik sesuai format Rupiah di Indonesia
        simbol.setGroupingSeparator('.');
        // Buat formatter dengan pola ribuan tanpa angka di belakang koma
        DecimalFormat formatter = new DecimalFormat("#,###", simbol);
        // Gabungkan awalan Rp dengan angka yang sudah diformat
        return "Rp" + formatter.format(nominal);
    }

    // Method buat nampilin daftar menu dan info diskon sebelum kasir input pesanan
    public static void tampilkanMenu() {
        // Cetak judul menu warung biar tampilan awal lebih rapi
        System.out.println("=== WARUNG KOPI BU SARI ===");
        // Tampilkan harga kopi pakai format Rupiah
        System.out.println("1. Kopi : " + formatRupiah(TARIF_KOPI));
        // Tampilkan harga teh pakai format Rupiah
        System.out.println("2. Teh  : " + formatRupiah(TARIF_TEH));
        // Kasih info promo diskon biar pembeli tahu syaratnya
        System.out.println("Promo   : Diskon 10% min. belanja " + formatRupiah(MINIMAL_DISKON));
        // Cetak garis pemisah antara menu dan bagian input
        System.out.println("---------------------------");
    }

    // Method buat ngitung total harga sebelum kena diskon
    public int hitungTotalHarga() {
        // Kalikan masing-masing jumlah pesanan dengan harganya lalu dijumlahin
        return (pesananKopi * TARIF_KOPI) + (pesananTeh * TARIF_TEH);
    }

    // Method buat nentuin besaran diskon berdasarkan total harga
    public int hitungDiskon(int totalHarga) {
        // Cek apakah total belanja sudah memenuhi syarat minimal diskon
        if (totalHarga >= MINIMAL_DISKON) {
            // Hitung 10% dari total harga lalu ubah ke int biar gak ada koma
            return (int) (totalHarga * PERSENTASE_DISKON);
        // Kalau total belanja masih di bawah batas minimal
        } else {
            // Tidak dapat potongan harga alias diskonnya 0
            return 0;
        }
    }

    // Method buat ngitung hasil akhir sekaligus nampilin struk ke layar
    public void cetakStruk() {
        // Ambil total harga kotor dari method hitungTotalHarga
        int totalHarga = hitungTotalHarga();
        // Hitung diskonnya pakai total harga yang barusan didapat
        int diskon = hitungDiskon(totalHarga);
        // Kurangi total harga dengan diskon buat dapet nominal yang harus dibayar
        int totalBayar = totalHarga - diskon;

        // Cetak garis pemisah sebelum rincian pembayaran
        System.out.println("---------------------------");
        // Tampilkan total harga pakai format Rupiah dan titik dua yang sejajar
        System.out.printf("%-11s : %s%n", "Total harga", formatRupiah(totalHarga));
        // Tampilkan besar diskon yang didapat pembeli
        System.out.printf("%-11s : %s%n", "Diskon", formatRupiah(diskon));
        // Tampilkan total akhir yang harus dibayar
        System.out.printf("%-11s : %s%n", "Total bayar", formatRupiah(totalBayar));
    }

    // Method bantu buat minta input angka biar gak nulis validasi dua kali
    private static int inputJumlahValid(Scanner scanner, String namaMenu) {
        // Variabel penampung sementara buat angka yang diketik user
        int angka;
        // Ulangi terus kalau user masukin angka negatif
        do {
            // Tampilkan prompt input dengan lebar yang rapi
            System.out.printf("%-11s : ", namaMenu);
            // Cek dulu apakah inputnya benar-benar angka biar program gak crash
            while (!scanner.hasNextInt()) {
                // Kasih tahu user kalau inputnya bukan bilangan bulat
                System.out.println("Input harus berupa angka bulat.");
                // Buang input yang salah supaya loop gak jalan terus-terusan
                scanner.next();
                // Tampilkan ulang prompt input
                System.out.printf("%-11s : ", namaMenu);
            }
            // Ambil angka bulat yang sudah valid dari keyboard
            angka = scanner.nextInt();
            // Tolak angka minus karena jumlah pesanan gak mungkin negatif
            if (angka < 0) {
                // Minta user masukin angka 0 atau lebih
                System.out.println("Jumlah pesanan tidak boleh kurang dari 0.");
            }
        // Loop berhenti kalau angka sudah 0 atau lebih
        } while (angka < 0);
        // Balikin angka yang sudah lolos validasi
        return angka;
    }

    // Method main sebagai titik awal program dijalankan
    public static void main(String[] args) {
        // Buat objek Scanner buat baca input dari terminal
        Scanner scanner = new Scanner(System.in);

        // Tampilkan daftar menu dan harga di awal program
        tampilkanMenu();

        // Minta input jumlah kopi yang valid dari user
        int kopi = inputJumlahValid(scanner, "Jumlah kopi");
        // Minta input jumlah teh yang valid dari user
        int teh = inputJumlahValid(scanner, "Jumlah teh");

        // Buat objek transaksi baru pakai data pesanan yang sudah diinput
        Soal1RNM transaksi = new Soal1RNM(kopi, teh);
        // Panggil method cetakStruk buat proses hitung dan tampilkan hasil
        transaksi.cetakStruk();

        // Tutup Scanner setelah selesai dipakai biar gak bocor resource
        scanner.close();
    }
}
