import java.util.Scanner;

public class praktikumArray16 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    

    System.out.println("===Menghitung IP Mahasiswa===");
    System.out.print("Masukan Jumlah Mata Kuliah :");
    int jumlahMataKuliah = sc.nextInt();
    System.out.println("-----------------------------");
    sc.nextLine();
    
    //Array 
    String[] namaMK = new String[jumlahMataKuliah];
    int[] sks = new int[jumlahMataKuliah];
    double[] nilaiAngka = new double[jumlahMataKuliah];
    double bobotN[] = new double[jumlahMataKuliah];
    String [] huruf = new String[jumlahMataKuliah];
    

    double totalBobot = 0;
    int totalSKS = 0;

    for (int i = 0; i < jumlahMataKuliah; i++) {
        System.out.print("Masukan nama mata kuliah ke-" + (i + 1) + ":");
        namaMK[i] = sc.nextLine();
       
        System.out.print("Masukan jumlah sks:");
        sks[i] = sc.nextInt();
        sc.nextLine();

        System.out.print("Nilai Angka:");
        nilaiAngka[i] = sc.nextDouble();
        sc.nextLine();
        System.out.println("-----------------------------");

     if (nilaiAngka[i] > 80 && nilaiAngka[i] <= 100) {
                huruf[i] = "A";
                bobotN[i] = 4.0;
            } else if (nilaiAngka[i] > 73) {
                huruf[i] = "B+";
                bobotN[i] = 3.5;
            } else if (nilaiAngka[i] > 65) {
                huruf[i] = "B";
                bobotN[i] = 3.0;
            } else if (nilaiAngka[i] > 60) {
                huruf[i] = "C+";
                bobotN[i] = 2.5;
            } else if (nilaiAngka[i] > 50) {
                huruf[i] = "C";
                bobotN[i] = 2.0;
            } else if (nilaiAngka[i] > 39) {
                huruf[i] = "D";
                bobotN[i] = 1.0;
            } else {
                huruf[i] = "E";
                bobotN[i] = 0.0;
            }
            
            totalBobot += bobotN[i] * sks[i];
            totalSKS += sks[i];
        }

        double ip = totalBobot / totalSKS;

        System.out.println("=================================");
        System.out.println("Hasil Konversi Nilai");
        System.out.println("=================================");
        System.out.printf("%-30s %-12s %-12s %-12s\n",
                "Nama MK", "Nilai Angka", "Nilai Huruf", "Bobot");

        for (int i = 0; i < jumlahMataKuliah; i++) {
            System.out.printf("%-30s %-12.2f %-12s %-12.2f\n",
                    namaMK[i],
                    nilaiAngka[i],
                    huruf[i],
                    bobotN[i]);
        }

        System.out.println("=====================================");
        System.out.printf("IP Semester : %.2f\n", ip);

        sc.close();
    }
}
