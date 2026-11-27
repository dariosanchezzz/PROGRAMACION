public class MetodosEjercicios {

    public static int calcularMaximo2(int num1, int num2) {
        if (num1 > num2) {
            return num1; 
        } else {
            return num2; 
        }
    }

    
    public static void main(String[] args) {
        int a = 10;
        int b = 25;

        int mayor = calcularMaximo(a, b); 

        System.out.println("El número mayor es: " + mayor);
    }
}