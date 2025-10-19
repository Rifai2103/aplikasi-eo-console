import java.util.Scanner;

public class Event {
    private String id;
    private String namaEvent;
    private String deskripsi;
    private int durasiJam; 

    public Event(String id, String namaEvent, String deskripsi, int durasiJam) {
        this.id = id;
        this.namaEvent = namaEvent;
        this.deskripsi = deskripsi;
        this.durasiJam = durasiJam;
    }

    public String getId() {
        return id;
    }

    public String getNamaEvent() {
        return namaEvent;
    }

    @Override
    public String toString() {
        return "ID=" + id + ", Event=" + namaEvent + ", Deskripsi=" + deskripsi + ", Durasi=" + durasiJam + " jam";
    }

    public void lihatData() {
        System.out.println("Data Event: " + toString());
    }
}
