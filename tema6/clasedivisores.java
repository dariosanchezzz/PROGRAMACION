public class clasedivisores {

    public static boolean esPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int divisores(int num) {
        if (num < 1) {
            return 0;
        } else {
            int contador = 0;
            for (int i = 2; i <= num; i++) {
                if (num % i == 0 && esPrimo(i)) {
                    contador++;
                }
            }
            return contador;
        }
    }
    public static void main(String[] args) {
        int num = 10;
        int primos = divisores(num);
        System.out.println("El número de divisores primos es " + primos);
    }
}