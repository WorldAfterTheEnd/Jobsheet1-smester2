import java.util.Scanner;

public class tugas2 {

    static Scanner input = new Scanner(System.in);


    // Tampil semua jadwal
    public static void tampilSemua(String[][] jadwal) {

        if (jadwal[0][0] == null) {
            System.out.println("Data belum diinput!");
            return;
        }

        System.out.println("\n===== SEMUA JADWAL =====");
        System.out.printf("%-25s %-15s %-10s %-15s\n",
                "Mata Kuliah", "Ruang", "Hari", "Jam");

        for (int i = 0; i < jadwal.length; i++) {
            System.out.printf("%-25s %-15s %-10s %-15s\n",
                    jadwal[i][0],
                    jadwal[i][1],
                    jadwal[i][2],
                    jadwal[i][3]);
        }
    }

    // Cari melalui hari
    public static void cariHari(String[][] jadwal) {

        System.out.print("\nMasukkan Hari: ");
        String cari = input.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][2] != null &&
                jadwal[i][2].equalsIgnoreCase(cari)) {

                System.out.println(jadwal[i][0] + " | "
                        + jadwal[i][1] + " | "
                        + jadwal[i][3]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada jadwal pada hari tersebut.");
        }
    }

    // Cari mata kuliah
    public static void cariMK(String[][] jadwal) {

        System.out.print("\nMasukkan Nama Mata Kuliah: ");
        String cari = input.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][0] != null &&
                jadwal[i][0].equalsIgnoreCase(cari)) {

                System.out.println("Ruang : " + jadwal[i][1]);
                System.out.println("Hari  : " + jadwal[i][2]);
                System.out.println("Jam   : " + jadwal[i][3]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Mata kuliah tidak ditemukan.");
        }
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah jadwal: ");
        int n = Integer.parseInt(input.nextLine());

        String[][] jadwal = new String[n][4];
         for (int i = 0; i < jadwal.length; i++) {
            System.out.println("\nJadwal ke-" + (i + 1));

            System.out.print("Nama Mata Kuliah : ");
            jadwal[i][0] = input.nextLine();

            System.out.print("Ruang            : ");
            jadwal[i][1] = input.nextLine();

            System.out.print("Hari             : ");
            jadwal[i][2] = input.nextLine();

            System.out.print("Jam              : ");
            jadwal[i][3] = input.nextLine();
        }
        System.out.println("\nData berhasil diinput!");

        int pilihan;

        //Tampilan menu
        do {
            System.out.println("\n===== MENU JADWAL =====");
            System.out.println("1. Tampilkan Semua Jadwal");
            System.out.println("2. Cari Berdasarkan Hari");
            System.out.println("3. Cari Berdasarkan Mata Kuliah");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = Integer.parseInt(input.nextLine());

            switch (pilihan) {
                case 1:
                    tampilSemua(jadwal);
                    break;
                case 2:
                    cariHari(jadwal);
                    break;
                case 3:
                    cariMK(jadwal);
                    break;
                default:
                    System.out.println("End");
            }

        } while (pilihan != 4);
    }
}
