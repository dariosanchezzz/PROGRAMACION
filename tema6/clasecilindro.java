public class clasecilindro {

    public static double cilindro (double radio, double altura) {
        double resultado;
       resultado = 3.14 * Math.pow(radio,2) * altura;
        return resultado;
    }
    public static void main(String[] args) {
        double altura = 1;
        double radio = 1;
        double volumen = cilindro(radio, altura);
        System.out.println("El volumen es " + volumen);
    }
}