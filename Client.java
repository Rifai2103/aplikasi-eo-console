import java.util.Scanner;

public class Client extends Pengguna {
    private String kontak;

    public Client(String id, String nama, String kontak) {
        super(id, nama);
        this.kontak = kontak;
    }

    public String getKontak() {
        return kontak;
    }

    @Override
    public void tambahData(Scanner scanner) {
        System.out.println("Tambah data Client: ID=" + id + ", Nama=" + nama + ", Kontak=" + kontak);
    }

    @Override
    public void lihatData() {
        System.out.println("Data Client: ID=" + id + ", Nama=" + nama + ", Kontak=" + kontak);
    }
}
