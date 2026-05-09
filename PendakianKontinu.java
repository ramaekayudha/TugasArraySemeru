import java.util.Scanner;

public class PendakianKontinu {
    // Peta koordinat (Baris 1–6, Kolom 1–12)
    static String[][] map = {
        {"P","X","X","X","X","X","X","X","X","H","H","H"},   // Baris 1
        {"H","X","H","H","H","X","X","P3","X","H","X","H"},  // Baris 2
        {"H","X","X","X","H","P4","H","H","H","H","X","H"},  // Baris 3
        {"H","TC","H","H","H","X","H","H","X","X","X","H"},  // Baris 4
        {"H","H","X","H","H","X","P2","X","X","X","X","H"},  // Baris 5
        {"P5","H","X","RK","H","X","H","H","H","H","H","P1"} // Baris 6
    };

    static String getNamaPos(String kode) {
        return switch (kode) {
            case "P1" -> "Pos Ranu Pane";
            case "P2" -> "Pos Watu Rejang";
            case "P3" -> "Pos 3";
            case "P4" -> "Pos 4";
            case "P5" -> "Pos Kalimati";
            case "RK" -> "Pos Ranu Kumbolo";
            case "TC" -> "Tanjakan Cinta";
            case "P"  -> "Puncak Mahameru";
            case "H"  -> "Rute Perjalanan";
            case "X"  -> "Jurang";
            default   -> "";
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row = 5, col = 11; // P1 (baris 6, kolom 12 → index 5,11)
        System.out.print("Masukkan tenaga awal: ");
        int tenaga = sc.nextInt(); sc.nextLine();

        int totalLangkah = 0, totalIstirahat = 0;
        String posisiTerakhir = "Pos Ranu Pane";
        boolean selesai = false;

        while (!selesai) {
            System.out.print("Masukkan langkah (string L,R,U,D,r atau q untuk keluar): ");
            String langkah = sc.nextLine();

            if (langkah.equalsIgnoreCase("q")) break;

            for (int i = 0; i < langkah.length(); i++) {
                char step = langkah.charAt(i);

                // Istirahat
                if (step == 'r') {
                    String kodePos = map[row][col];
                    if (kodePos.equals("P2") || kodePos.equals("P3") || kodePos.equals("P4") ||
                        kodePos.equals("P5") || kodePos.equals("RK") || kodePos.equals("TC")) {
                        tenaga += 10;
                        totalIstirahat++;
                        System.out.println("Langkah " + (i+1) + ": Istirahat di " + getNamaPos(kodePos) + " → tenaga " + tenaga);
                    } else {
                        System.out.println("Langkah " + (i+1) + ": Istirahat hanya diperbolehkan di Pos!");
                    }
                    continue;
                }

                // Gerakan
                if (step == 'L') col--;
                else if (step == 'R') col++;
                else if (step == 'U') row--;
                else if (step == 'D') row++;
                else {
                    System.out.println("Langkah " + (i+1) + ": Input tidak valid!");
                    continue;
                }

                tenaga--; totalLangkah++;

                // Validasi
                if (row<0||row>=map.length||col<0||col>=map[0].length) {
                    System.out.println("Langkah " + (i+1) + ": Keluar jalur! Pendakian gagal.");
                    posisiTerakhir = "Keluar jalur"; selesai = true; break;
                }
                if ("X".equals(map[row][col])) {
                    System.out.println("Langkah " + (i+1) + ": Jalur anda salah, anda masuk ke jurang/blank 45");
                    posisiTerakhir = "Jurang"; selesai = true; break;
                }
                if (tenaga<=0) {
                    System.out.println("Langkah " + (i+1) + ": Tenaga habis! Pendakian gagal.");
                    posisiTerakhir = "Tenaga habis"; selesai = true; break;
                }

                // Progress
                String kodePos = map[row][col];
                String namaPos = getNamaPos(kodePos);

                if (kodePos.equals("P")) {
                    System.out.println("Langkah " + (i+1) + ": Sampai " + namaPos + " → tenaga " + tenaga);
                    System.out.println("Selamat, Pendakian anda berhasil mencapai Puncak Mahameru!");
                    posisiTerakhir = namaPos; selesai = true; break;
                } else {
                    System.out.println("Langkah " + (i+1) + ": Sampai di " + namaPos + " → tenaga " + tenaga);
                    posisiTerakhir = namaPos;
                }
            }
        }

        System.out.println("\n=== Laporan Akhir ===");
        System.out.println("Total langkah : " + totalLangkah);
        System.out.println("Total istirahat : " + totalIstirahat);
        System.out.println("Posisi terakhir : " + posisiTerakhir);
        System.out.println("Tenaga tersisa : " + tenaga);

        sc.close();
    }
}
