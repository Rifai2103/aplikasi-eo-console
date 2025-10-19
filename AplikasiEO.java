import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class AplikasiEO {
    private ArrayList<Client> daftarClient = new ArrayList<>();
    private ArrayList<Staff> daftarStaff = new ArrayList<>();
    private ArrayList<Event> daftarEvent = new ArrayList<>();
    private ArrayList<Booking> daftarBooking = new ArrayList<>();
    private boolean adminAktif = false;

    public void inisialisasiData() {
        daftarClient.add(new Client("A1", "PT. Tambah Rezeki", "081234567890"));
        daftarStaff.add(new Staff("AH", "Andi Hermawan", "Koordinator"));
        daftarEvent.add(new Event("PNK", "Pernikahan", "Paket lengkap pernikahan", 12));
    }

    public boolean loginAdmin(String username, String password) {
        if ("admin".equals(username) && "pass".equals(password)) {
            adminAktif = true;
            return true;
        }
        return false;
    }

    public void mengelolaClient(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Data  2. Lihat Data");
        int opsi = scanner.nextInt(); scanner.nextLine();
        if (opsi == 1) {
            System.out.print("ID: "); String id = scanner.nextLine();
            System.out.print("Nama: "); String nama = scanner.nextLine();
            System.out.print("Kontak: "); String kontak = scanner.nextLine();
            Client c = new Client(id, nama, kontak);
            daftarClient.add(c);
            c.tambahData(scanner);
        } else if (opsi == 2) {
            for (Client c : daftarClient) c.lihatData();
        } else {
            System.out.println("Opsi tidak dikenal.");
        }
    }

    public void mengelolaStaff(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Data  2. Lihat Data");
        int opsi = scanner.nextInt(); scanner.nextLine();
        if (opsi == 1) {
            System.out.print("ID: "); String id = scanner.nextLine();
            System.out.print("Nama: "); String nama = scanner.nextLine();
            System.out.print("Jabatan: "); String jabatan = scanner.nextLine();
            Staff s = new Staff(id, nama, jabatan);
            daftarStaff.add(s);
            s.tambahData(scanner);
        } else if (opsi == 2) {
            for (Staff s : daftarStaff) s.lihatData();
        } else {
            System.out.println("Opsi tidak dikenal.");
        }
    }

    public void mengelolaEvent(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Data  2. Lihat Data");
        int opsi = scanner.nextInt(); scanner.nextLine();
        if (opsi == 1) {
            System.out.print("ID: "); String id = scanner.nextLine();
            System.out.print("Nama Event: "); String namaEvent = scanner.nextLine();
            System.out.print("Deskripsi: "); String desc = scanner.nextLine();
            System.out.print("Durasi (jam): "); int durasi = scanner.nextInt(); scanner.nextLine();
            Event e = new Event(id, namaEvent, desc, durasi);
            daftarEvent.add(e);
            System.out.println("Tambah data Event: " + e.toString());
        } else if (opsi == 2) {
            for (Event e : daftarEvent) e.lihatData();
        } else {
            System.out.println("Opsi tidak dikenal.");
        }
    }

    public void mengelolaBooking(Scanner scanner) {
        System.out.println("Opsi: 1. Buat Booking  2. Lihat Booking  3. Update Status Booking");
        int opsi = scanner.nextInt(); scanner.nextLine();
        if (opsi == 1) {
            System.out.print("ID Client: "); String idClient = scanner.nextLine();
            Client selectedClient = null;
            for (Client c : daftarClient) if (c.getId().equals(idClient)) { selectedClient = c; break; }

            System.out.print("ID Event: "); String idEvent = scanner.nextLine();
            Event selectedEvent = null;
            for (Event e : daftarEvent) if (e.getId().equals(idEvent)) { selectedEvent = e; break; }

            System.out.print("Tanggal Event (YYYY-MM-DD): "); String tgl = scanner.nextLine();
            LocalDate tanggal;
            try {
                tanggal = LocalDate.parse(tgl);
            } catch (Exception ex) {
                System.out.println("Format tanggal salah.");
                return;
            }

            System.out.println("Pilih Staff (masukkan ID):");
            for (Staff s : daftarStaff) System.out.println("- " + s.getId() + " : " + s.getNama());
            System.out.print("ID Staff: "); String idStaff = scanner.nextLine();
            Staff selectedStaff = null;
            for (Staff s : daftarStaff) if (s.getId().equals(idStaff)) { selectedStaff = s; break; }

            if (selectedClient != null && selectedEvent != null && selectedStaff != null) {
                String idBooking = "BK" + (daftarBooking.size() + 1);
                Booking bk = new Booking(idBooking, selectedClient, selectedEvent, selectedStaff, tanggal);
                daftarBooking.add(bk);
                System.out.println("Booking berhasil:");
                bk.lihatData();
            } else {
                System.out.println("Client/Event/Staff tidak ditemukan. Pastikan ID benar.");
            }
        } else if (opsi == 2) {
            for (Booking bk : daftarBooking) bk.lihatData();
        } else if (opsi == 3) {
            System.out.print("ID Booking: "); String idBk = scanner.nextLine();
            Booking target = null;
            for (Booking bk : daftarBooking) if (bk.getId().equals(idBk)) { target = bk; break; }
            if (target == null) {
                System.out.println("Booking tidak ditemukan.");
                return;
            }
            System.out.println("Opsi: 1. Set Selesai 2. Set Batal 3. Set Lunas 4. Set Belum Bayar");
            int o = scanner.nextInt(); scanner.nextLine();
            switch (o) {
                case 1: target.setStatus("Selesai"); System.out.println("Status diubah menjadi Selesai."); break;
                case 2: target.setStatus("Batal"); System.out.println("Status diubah menjadi Batal."); break;
                case 3: target.setStatusPembayaran("Lunas"); System.out.println("Status pembayaran: Lunas."); break;
                case 4: target.setStatusPembayaran("Belum"); System.out.println("Status pembayaran: Belum."); break;
                default: System.out.println("Opsi tidak dikenal.");
            }
        } else {
            System.out.println("Opsi tidak dikenal.");
        }
    }
}
