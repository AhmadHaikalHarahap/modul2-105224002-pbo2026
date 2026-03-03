import java.util.Scanner;

public class Tugas4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan total detik: ");
        int totalDetik = sc.nextInt();
        int jam = totalDetik / 3600;
        int sisaDetik = totalDetik % 3600;
        int menit = sisaDetik / 60;
        int detik = sisaDetik % 60;

        System.out.println("\nHasil konversi: " 
                + jam + " Jam, " 
                + menit + " Menit, " 
                + detik + " Detik.");

        sc.close();
    }
}