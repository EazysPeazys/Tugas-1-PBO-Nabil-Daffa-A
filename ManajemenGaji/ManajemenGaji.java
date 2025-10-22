package ManajemenGaji;

import java.util.ArrayList;
import java.util.List;
import nritix.apparel.Karyawan;

public class ManajemenGaji {
    private final List<Karyawan> daftarKaryawan = new ArrayList<>();

    public void tambahKaryawan(Karyawan karyawan) {
        daftarKaryawan.add(karyawan);
    }

    public void tampilkanTotalGaji() {
        System.out.println("===== SISTEM GAJI Nritix.Apparel =====");

        double totalGaji = 0; // (Tambahkan variabel penampung total gaji)

        for (Karyawan k : daftarKaryawan) {
            System.out.println("Nama Karyawan : " + k.getNama());
            System.out.println("Tipe Karyawan : " + k.getClass().getSimpleName());
            System.out.println("Gaji Diterima : Rp " + String.format("%,.0f", k.hitungGaji()));
            System.out.println("------------------------------------");

            totalGaji += k.hitungGaji(); // (Akumulasikan gaji tiap karyawan)
        }

        // Tampilkan total gaji di akhir
        System.out.println("Total Semua Gaji : Rp " + String.format("%,.0f", totalGaji));
    }
}
