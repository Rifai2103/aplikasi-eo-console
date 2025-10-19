import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AplikasiEO app = new AplikasiEO();

        app.inisialisasiData();

        boolean loginSuccess = false;
        while (!loginSuccess) {
            System.out.println("Login Aplikasi Event Organizer");
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (app.loginAdmin(username, password)) {
                loginSuccess = true;
                System.out.println("Login berhasil!");
            } else {
                System.out.println("Username atau password salah. Coba lagi.");
            }
        }

        boolean running = true;
        while (running) {
            System.out.println("\nMenu Aplikasi Event Organizer");
            System.out.println("1. Client");
            System.out.println("2. Staff");
            System.out.println("3. Event");
            System.out.println("4. Booking");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt(); scanner.nextLine();

            switch (pilihan) {
                case 1: app.mengelolaClient(scanner); break;
                case 2: app.mengelolaStaff(scanner); break;
                case 3: app.mengelolaEvent(scanner); break;
                case 4: app.mengelolaBooking(scanner); break;
                case 5: running = false; break;
                default: System.out.println("Pilihan tidak valid."); break;
            }
        }

        System.out.println("Terima kasih. Program selesai.");
        scanner.close();
    }
}
