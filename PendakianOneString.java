import java.util.Scanner;

public class PendakianOneString {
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
        switch (kode) {
            case "P1": return "Pos Ranu Pane";
            case "P2": return "Pos Watu Rejang";
            case "P3": return "Pos 3";
            case "P4": return "Pos 4";
            case "P5": return "Pos Kalimati";
            case "RK": return "Pos Ranu Kumbolo";
            case "TC": return "Tanjakan Cinta";
            case "P":  return "Puncak Mahameru";
            case "H":  return "Jalur biasa";
            case "X":  return "Jurang";
            default:   return "";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row = 5, col = 11; // P1 (baris 6, kolom 12 → index 5,11)
        System.out.print("Masukkan tenaga awal: ");
        int tenaga = sc.nextInt(); sc.nextLine();

        System.out.print("Masukkan langkah (L,R,U,D,r): ");
        String langkah = sc.nextLine();

        int totalLangkah = 0, totalIstirahat = 0;
        String posisiTerakhir = "Pos Ranu Pane";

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
                    System.out.println("Langkah " + (i+1) + ": Mohon maaf, istirahat hanya diperbolehkan di Pos yang tersedia");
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
                posisiTerakhir = "Keluar jalur"; break;
            }
            if ("X".equals(map[row][col])) {
                System.out.println("Langkah " + (i+1) + ": Jalur anda salah, anda masuk ke jurang/blank 45");
                posisiTerakhir = "Jurang"; break;
            }
            if (tenaga<=0) {
                System.out.println("Langkah " + (i+1) + ": Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
                posisiTerakhir = "Tenaga habis"; break;
            }

            // Progress
            String kodePos = map[row][col];
            String namaPos = getNamaPos(kodePos);

            if (kodePos.equals("P")) {
                System.out.println("Langkah " + (i+1) + ": Sampai " + namaPos + " → tenaga " + tenaga);
                System.out.println("Selamat, Pendakian anda berhasil mencapai Puncak Mahameru");
                posisiTerakhir = namaPos; break;
            } else if (!kodePos.equals("")) {
                System.out.println("Langkah " + (i+1) + ": Sampai di " + namaPos + " → tenaga " + tenaga);
                posisiTerakhir = namaPos;
            } else {
                System.out.println("Langkah " + (i+1) + ": Berjalan di jalur biasa → tenaga " + tenaga);
                posisiTerakhir = "Jalur biasa";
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
