import java.util.Scanner;

public class Staff extends Pengguna {
    private String jabatan;

    public Staff(String id, String nama, String jabatan) {
        super(id, nama);
        this.jabatan = jabatan;
    }

    public String getJabatan() {
        return jabatan;
    }

    @Override
    public void tambahData(Scanner scanner) {
        System.out.println("Tambah data Staff: ID=" + id + ", Nama=" + nama + ", Jabatan=" + jabatan);
    }

    @Override
    public void lihatData() {
        System.out.println("Data Staff: ID=" + id + ", Nama=" + nama + ", Jabatan=" + jabatan);
    }
}
