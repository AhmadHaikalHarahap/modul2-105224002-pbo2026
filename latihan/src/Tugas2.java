import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan suhu dalam Celcius: ");
        double c = sc.nextDouble();
        double f = (9.0 / 5.0 * c) + 32;
        double k = c + 273.15;
        double r = 4.0 / 5.0 * c;
        System.out.printf("\nFahrenheit: %.2f\n", f);
        System.out.printf("Kelvin: %.2f\n", k);
        System.out.printf("Reamur: %.2f\n", r);

        sc.close();
    }
}