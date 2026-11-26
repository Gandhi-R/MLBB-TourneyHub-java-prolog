import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TournamentManager manager = new TournamentManager();
        Scanner scanner = new Scanner(System.in);

        // Seed data awal agar siap langsung diuji
        seedDummyData(manager);

        boolean running = true;
        while (running) {
            System.out.println("\n=== MLBB TOURNEYHUB MANAGEMENT ===");
            System.out.println("1. Daftarkan Tim Baru");
            System.out.println("2. Tambah Pemain ke Roster Tim");
            System.out.println("3. Input Hasil Pertandingan (BO3)");
            System.out.println("4. Lihat Klasemen & Tim Lolos Playoff");
            System.out.println("5. Lihat Semua Entitas (Polymorphism View)");
            System.out.println("6. Ekspor Fakta ke Prolog");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // bersihkan buffer

                switch (choice) {
                    case 1 -> {
                        System.out.print("ID Tim (misal T005): ");
                        String id = scanner.nextLine().toUpperCase();
                        System.out.print("Nama Tim: ");
                        String name = scanner.nextLine();
                        manager.registerTeam(new Team(id, name));
                        System.out.println("Tim berhasil didaftarkan!");
                    }
                    case 2 -> {
                        System.out.print("ID Tim Tujuan: ");
                        Team team = manager.getTeam(scanner.nextLine());
                        System.out.print("ID Pemain (misal P21): ");
                        String pId = scanner.nextLine().toUpperCase();
                        System.out.print("Nama Asli: ");
                        String pName = scanner.nextLine();
                        System.out.print("IGN (Nickname): ");
                        String ign = scanner.nextLine();
                        System.out.print("Role (gold/exp/mid/jungle/roam): ");
                        String role = scanner.nextLine();
                        team.addPlayer(new Player(pId, pName, ign, role));
                        System.out.println("Pemain berhasil ditambahkan ke " + team.getName());
                    }
                    case 3 -> {
                        System.out.print("ID Match (misal M04): ");
                        String mId = scanner.nextLine().toUpperCase();
                        System.out.print("ID Tim A: ");
                        String tA = scanner.nextLine().toUpperCase();
                        System.out.print("ID Tim B: ");
                        String tB = scanner.nextLine().toUpperCase();
                        System.out.print("Skor Tim A: ");
                        int sA = scanner.nextInt();
                        System.out.print("Skor Tim B: ");
                        int sB = scanner.nextInt();
                        scanner.nextLine();
                        manager.recordMatch(mId, tA, tB, sA, sB);
                        System.out.println("Hasil pertandingan berhasil dicatat!");
                    }
                    case 4 -> {
                        System.out.println("\n--- KLASEMEN SEMENTARA ---");
                        int rank = 1;
                        for (Team t : manager.getLeaderboard()) {
                            System.out.println(rank++ + ". " + t.getSummary());
                        }
                        System.out.println("\n--- TIM LOLOS PLAYOFF (Poin >= 6) ---");
                        manager.getPlayoffQualifiers().forEach(t -> System.out.println("- " + t.getName()));
                    }
                    case 5 -> {
                        System.out.println("\n--- DAFTAR ENTITAS TURNAMEN ---");
                        manager.printAllEntitiesSummary();
                    }
                    case 6 -> {
                        System.out.println("\nSalin output berikut ke file tournament_kb.pl:");
                        System.out.println(manager.exportPrologFacts());
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Pilihan menu tidak tersedia.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa angka bulat!");
                scanner.nextLine(); // cegah infinite loop scanner
            } catch (Exception e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void seedDummyData(TournamentManager manager) {
        try {
            String[] roles = {"gold", "exp", "mid", "jungle", "roam"};
            Team t1 = new Team("T001", "RRQ_Hoshi_KW");
            Team t2 = new Team("T002", "ONIC_Esports_KW");
            Team t3 = new Team("T003", "EVOS_Glory_KW");
            Team t4 = new Team("T004", "Alter_Ego_KW"); // sengaja tidak lengkap rosternya

            for (int i = 0; i < 5; i++) {
                t1.addPlayer(new Player("P1" + i, "Player1" + i, "Skylar" + i, roles[i]));
                t2.addPlayer(new Player("P2" + i, "Player2" + i, "Kairi" + i, roles[i]));
                t3.addPlayer(new Player("P3" + i, "Player3" + i, "Branz" + i, roles[i]));
            }
            t4.addPlayer(new Player("P41", "Udil", "UdilKW", "mid")); 

            manager.registerTeam(t1);
            manager.registerTeam(t2);
            manager.registerTeam(t3);
            manager.registerTeam(t4);

            // Simulasi match: T001 menang atas T002, T002 menang atas T003
            manager.recordMatch("M01", "T001", "T002", 2, 0);
            manager.recordMatch("M02", "T002", "T003", 2, 1);
        } catch (Exception e) {
            System.out.println("Seed data gagal " + e.getMessage());
        }
    }
}