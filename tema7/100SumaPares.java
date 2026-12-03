public class 100SumaPares {

    public static void main(String[] args) {

        int[] a = new int[100];
        int suma = 0;

        for (int i = 0; i < a.length; i++) {
            a[i] = (i + 1) * 2;
            suma += a[i];
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.println("\nLa suma es: " + suma);
    }
}