public class ProsesAkhirBulan {
    // [BARU] field bertipe interface, bukan EmailNotifikasi/SmsNotifikasi
    private final Notifikasi notifikasi;

    // [BARU] constructor injection: alat notifikasi "dicolokkan" dari luar (dari main)
    public ProsesAkhirBulan(Notifikasi notifikasi) {
        this.notifikasi = notifikasi;
    }

    public void potongBiayaAdmin(Rekening[] semua) {
        for (Rekening r : semua) {
            int biaya = r.potongBiayaAdmin();
            // [UBAH] sebelumnya: System.out.printf("%s biaya admin  : %s%n", ...)
            notifikasi.kirim(r.getNomor(), "biaya admin " + Rekening.formatRupiah(biaya));
        }
    }

    public void tambahBunga(BerBunga[] berbunga) {
        for (BerBunga b : berbunga) {
            int bunga = b.tambahBunga();
            // [UBAH] sebelumnya: System.out.printf("%s bunga        : %s%n", ...)
            notifikasi.kirim(b.getNomor(), "bunga " + Rekening.formatRupiah(bunga));
        }
    }

    // [UBAH] parameter: Rekening[] -> BisaDitarik[] (dari ISP)
    public void autodebet(BisaDitarik[] semua, int jumlah) {
        for (BisaDitarik r : semua) {
            // [UBAH] sebelumnya: printf dengan teks "gagal" atau nominal
            if (r.tarik(jumlah)) {
                notifikasi.kirim(r.getNomor(),
                        "autodebet " + Rekening.formatRupiah(jumlah) + " berhasil");
            } else {
                notifikasi.kirim(r.getNomor(), "autodebet gagal");
            }
        }
    }
    // Tidak ada System.out dan tidak ada "new" di kelas ini
}