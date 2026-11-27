// [BARU] Abstraksi ("colokan standar") untuk mengirim pesan (DIP)
public interface Notifikasi {
    void kirim(String nomor, String pesan);
}