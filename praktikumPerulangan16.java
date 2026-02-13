import java.util.Scanner;

public class praktikumPerulangan16 {
    public static void main(String[] args){
        String nim;
        Scanner scanner = new Scanner(System.in);   
        System.out.print("Masukkan NIM Anda: ");
        nim = scanner.nextLine();


        int n = Integer.parseInt(nim.substring(nim.length() - 2));
        if (n < 10) {
            n += 10;
        }
       
        //bilangan kelipatan 3 dicetak dengan #, dan bilangan genap selain kelipatan 3 dicetak sesuai angkanya, bilangan ganjil dicetak dengan *, bilangan 10 dan 15 tidak dicetak.
        for (int i = 1; i <= n; i++) {
            if (i == 10 || i == 15) {
                continue; // Melewati iterasi untuk 10 dan 15
            } else if (i % 3 == 0) {
                System.out.print("# ");
            } else if (i % 2 == 0) {
                System.out.print(i + " ");
            } else {
                System.out.print("* ");
            }

        }


    }
}