package nritix.apparel;

import ManajemenGaji.ManajemenGaji;

public class NritixApparel {
    public static void main(String[] args) {
        // Membuat objek manajemen gaji
        ManajemenGaji manajemen = new ManajemenGaji();

        // Membuat objek Karyawan Kontrak dan Paruh Waktu
        KaryawanKontrak kontrak = new KaryawanKontrak("Nabil Daffa Athalasyah", "KK001", "Samarinda", 9000000, 1000000);
        KaryawanParuhWaktu paruh = new KaryawanParuhWaktu("Athalasyah Nabil", "KPW002", "Yogyakarta", 50, 50000);

        // Menambahkan ke daftar karyawan
        manajemen.tambahKaryawan(kontrak);
        manajemen.tambahKaryawan(paruh);

        // Menampilkan total gaji
        manajemen.tampilkanTotalGaji();
    }
}
