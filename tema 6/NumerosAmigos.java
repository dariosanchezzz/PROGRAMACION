public class NumerosAmigos {

    public static int sumaDivisores(int n) {
        int suma = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma = suma + i;
            }
        }

        return suma;
    }

    public static boolean sonAmigos(int a, int b) {
        int sumaA = sumaDivisores(a);
        int sumaB = sumaDivisores(b);

        if (sumaA == sumaB) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int num1 = 6;
        int num2 = 28;

        boolean resultado = sonAmigos(num1, num2);

        if (resultado == true) {
            System.out.println(num1 + " y " + num2 + " son amigos.");
        } else {
            System.out.println(num1 + " y " + num2 + " NO son amigos.");
        }
    }
}