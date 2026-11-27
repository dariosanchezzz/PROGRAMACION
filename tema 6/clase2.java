public class clase2 {

    public static int max(int num1, int num2) {
        int result;
        if (num1 > num2) {
            result = num1;
        } else {
            result = num2;
        }
        return result;
    }

    public static void main(String[] args) {
        int a = 8;
        int b = 15;
        int mayor = max(a, b);
        System.out.println("El mayor entre " + a + " y " + b + " es: " + mayor);
    }
}