package tugas;

// Nama : Andriansyah 
// NPM  : 2410010379

public class MainTugas {

    public static void main(String[] args) {

        // Array mata kuliah
        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Pemrograman Web"
        };

        System.out.println("=== DAFTAR MATA KULIAH ===");

        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(
                new Mahasiswa("Andi", "240801001", 85));

        kelas.tambahMahasiswa(
                new Mahasiswa("Budi", "240801002", 70));

        kelas.tambahMahasiswa(
                new Mahasiswa("Citra", "240801003", 55));

        kelas.tambahMahasiswa(
                new Mahasiswa("Doni", "240801004", 90));

        kelas.tambahMahasiswa(
                new Mahasiswa("Eka", "240801005", 65));

        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata Nilai : "
                + kelas.hitungRataRata());

        System.out.println("Jumlah Lulus : "
                + kelas.jumlahLulus());

        System.out.println();

        // Menambah mahasiswa baru
        kelas.tambahMahasiswa(
                new Mahasiswa("Fani", "240801006", 80));

        System.out.println(
                "Jumlah mahasiswa terbaru : "
                + kelas.jumlahMahasiswa());
    }
}