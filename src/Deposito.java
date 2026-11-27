// Deposito TIDAK implements BisaDitarik karena uangnya dikunci sampai jatuh tempo
public class Deposito extends Rekening implements BerBunga {
    private double bungaPersen;

    public Deposito(String nomor, String pemilik, int saldo, double bungaPersen) {
        super(nomor, pemilik, saldo);
        this.bungaPersen = bungaPersen;
    }

    @Override
    public int biayaAdminBulanan() {
        return 0;
    }

    @Override
    public int tambahBunga() {
        int bunga = (int) (saldo * bungaPersen / 100);
        setor(bunga);
        return bunga;
    }

    // [HAPUS] method tarik() yang selalu "return false" dihapus (method palsu).
    // Kode lamanya:
    // @Override
    // public boolean tarik(int jumlah) { return false; }

    @Override
    public String keterangan() {
        return "Deposito, bunga " + bungaPersen + "% per bulan";
    }
}