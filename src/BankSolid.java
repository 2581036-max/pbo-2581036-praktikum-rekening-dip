public class BankSolid {
    public static void main(String[] args) {
        Tabungan ani = new Tabungan("101", "Ani", 1000000, 2.5);
        Tabungan citra = new Tabungan("102", "Citra", 300000, 2.0);
        Giro budi = new Giro("201", "Budi", 200000, 500000);
        Deposito dewi = new Deposito("301", "Dewi", 5000000, 4.0);



        Rekening[] semua = { ani, citra, budi, dewi };
        BerBunga[] berbunga = { ani, citra, dewi };

        // [BARU] daftar yang bisa ditarik, Dewi (Deposito) sengaja tidak ikut
        BisaDitarik[] bisaDitarik = { ani, citra, budi };


        // [BARU] satu-satunya tempat yang memilih jenis notifikasi
        Notifikasi notifikasi = new EmailNotifikasi();

        // [UBAH] sebelumnya: new ProsesAkhirBulan() tanpa argumen
        ProsesAkhirBulan proses = new ProsesAkhirBulan(notifikasi);
        LaporanBank laporan = new LaporanBank();

        laporan.cetakDaftar("========== REKENING AWAL ==========", semua);
        System.out.println();
        System.out.println("========== AKHIR BULAN ============");
        proses.potongBiayaAdmin(semua);
        proses.tambahBunga(berbunga);
        // [UBAH] sebelumnya: proses.autodebet(semua, 50000);
        proses.autodebet(bisaDitarik, 50000);
        System.out.println();
        laporan.cetakDaftar("========== REKENING AKHIR =========", semua);
        laporan.cetakTotal(semua);

        // ===== Jawaban ketentuan nomor 5 (uji ISP) =====
        // Percobaan: BisaDitarik[] salah = { ani, dewi };
        // Error: incompatible types: Deposito cannot be converted to BisaDitarik
        // (salin pesan persis dari compiler Anda, bisa sedikit berbeda)

        // ===== Jawaban ketentuan nomor 6 (uji SMS) =====
        // Mengganti new EmailNotifikasi() menjadi new SmsNotifikasi()
        // hanya mengubah 1 baris (di main). ProsesAkhirBulan tidak diubah sama sekali.
    }
}