package tugas;

import java.util.ArrayList;

public class KelasKuliah {

    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    public double hitungRataRata() {

        double total = 0;

        for (Mahasiswa mhs : daftarMahasiswa) {
            total += mhs.getNilai();
        }

        return total / daftarMahasiswa.size();
    }

    public int jumlahLulus() {

        int jumlah = 0;

        for (Mahasiswa mhs : daftarMahasiswa) {

            if (mhs.lulus()) {
                jumlah++;
            }
        }

        return jumlah;
    }

    public void tampilkanSemua() {

        System.out.println("=== DATA MAHASISWA ===");

        for (Mahasiswa mhs : daftarMahasiswa) {

            String status;

            if (mhs.lulus()) {
                status = "Lulus";
            } else {
                status = "Tidak Lulus";
            }

            System.out.println(
                    "Nama : " + mhs.getNama()
                    + " | NPM : " + mhs.getNpm()
                    + " | Nilai : " + mhs.getNilai()
                    + " | " + status);
        }
    }

    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}