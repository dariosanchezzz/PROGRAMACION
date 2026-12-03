import java.util.Scanner;

public class 10Media {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[10];
        int suma = 0;

        for (int i = 0; i < a.length; i++) {
            System.out.print("Introduce un número: ");
            a[i] = sc.nextInt();
            suma += a[i];
        }

        double media = (double) suma / a.length;

        System.out.println("La media es: " + media);

        sc.close();
    }
}