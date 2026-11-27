public class clase3 {

    public static int max(int num1, int num2, int num3) {
        int result;
        if (num1 > num2 && num3 < num2) {
            result = num1;
        } else if (num2 > num1 && num3 < num1) {
            result = num2;
        }
            else {
                result = num3;
        } 

        return result;
    }
    public static void main(String[] args) {
        int a = 8;
        int b = 15;
        int c = 30;
        int mayor = max(a, b, c);
        System.out.println("El mayor entre " + a + ", " + b + " y " + c +" es: " + mayor);
    }
}