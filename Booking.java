import java.time.LocalDate;

public class Booking {
    private String id;
    private Client client;
    private Event event;
    private Staff staff;
    private LocalDate tanggal;
    private String status; 
    private String statusPembayaran; 

    public Booking(String id, Client client, Event event, Staff staff, LocalDate tanggal) {
        this.id = id;
        this.client = client;
        this.event = event;
        this.staff = staff;
        this.tanggal = tanggal;
        this.status = "Dijadwalkan";
        this.statusPembayaran = "Belum";
    }

    public String getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public Event getEvent() {
        return event;
    }

    public Staff getStaff() {
        return staff;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public String getStatus() {
        return status;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public void lihatData() {
        System.out.println("Booking: ID=" + id +
                ", Client=" + client.getNama() +
                ", Event=" + event.getNamaEvent() +
                ", Tanggal=" + tanggal +
                ", Staff=" + staff.getNama() +
                ", Status=" + status +
                ", Pembayaran=" + statusPembayaran);
    }
}
