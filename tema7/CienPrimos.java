public class CienPrimos {

    public static void main(String[] args) {

        int[] a = new int[100];

        for (int i = 0; i < a.length; i++) {
            a[i] = i + 1;
        }

        for (int i = 0; i < a.length; i++) {
            if (esPrimo(a[i])) {
                System.out.print(a[i] + " ");
            }
        }
    }

    public static boolean esPrimo(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}