import java.util.Scanner;
public class pemilihan16 {
    public static void main(String[] args){
        int nilaiTugas, nilaiKuis, nilaiUTS, nilaiUAS;
        double nilaiAkhir;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nilai Tugas: ");
        nilaiTugas = scanner.nextInt();
        System.out.print("Masukkan nilai Kuis: ");
        nilaiKuis = scanner.nextInt();
        System.out.print("Masukkan nilai UTS: ");   
        nilaiUTS = scanner.nextInt();
        System.out.print("Masukkan nilai UAS: ");
        nilaiUAS = scanner.nextInt();

        //jika user meninput nilai diluar 0-100 maka tampilkan pesan "Nilai tidak valid"
        if (nilaiTugas < 0 || nilaiTugas > 100 || nilaiKuis < 0 || nilaiKuis > 100 || nilaiUTS < 0 || nilaiUTS > 100 || nilaiUAS < 0 || nilaiUAS > 100) {
            System.out.println("Nilai tidak valid");
        } else {
            //hitung nilai akhir
            nilaiAkhir = (0.2 * nilaiTugas) + (0.2 * nilaiKuis) + (0.3 * nilaiUTS) + (0.3 * nilaiUAS);
        
            System.out.println("Nilai Akhir: " + nilaiAkhir);
            
            //tentukan grade nilai akhir
            if (nilaiAkhir > 80 && nilaiAkhir <= 100) {
                System.out.println("Grade: A");
            } else if (nilaiAkhir > 73 && nilaiAkhir <= 80) {
                System.out.println("Grade: B+");
            } else if (nilaiAkhir > 65 && nilaiAkhir <= 73) {
                System.out.println("Grade: B");
            } else if (nilaiAkhir > 60 && nilaiAkhir <= 65) {
                System.out.println("Grade: C+");
            } else if (nilaiAkhir > 50 && nilaiAkhir <= 60) {
                System.out.println("Grade: C");
            } else if (nilaiAkhir > 39 && nilaiAkhir <= 50) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: E");
            }

            //Grade A sampai C Lulus, sedangkan D dan E Tidak Lulus
            if (nilaiAkhir > 50) {
                System.out.println("Keterangan: Lulus");
            } else {
                System.out.println("Keterangan: Tidak Lulus");
            }

        }
    }
}
