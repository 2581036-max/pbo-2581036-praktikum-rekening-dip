// [BARU] Interface kecil khusus kemampuan menarik uang (ISP)
public interface BisaDitarik {
    boolean tarik(int jumlah);
    String getNomor();   // sudah diwarisi dari Rekening, jadi Tabungan dan Giro tidak perlu menulis ulang
}