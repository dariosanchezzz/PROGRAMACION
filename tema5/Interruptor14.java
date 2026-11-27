import java.util.Scanner;

public class Interruptor14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        boolean encontrado14 = false;

        System.out.println("Introduce números (el 27 para terminar):");

        while (true) {
            int numero = sc.nextInt();
           
            if (numero == 27) {
                break; 
            }

            if (numero == 14) {
                encontrado14 = true; 
            }
        }
        
        if (encontrado14 == true) { 
            System.out.println("Sí, el número 14 fue leído alguna vez.");
        } else {
            System.out.println("No, el número 14 NO se leyó nunca.");
        }
    }
}