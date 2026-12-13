
import java.util.Scanner;

public class EstadisticasDeportivas{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] puntos = new int[0];
        boolean salir = false;
        int opcion;

        System.out.print("Introduce el nombre del jugador: ");
        String nombre = sc.nextLine();
        while (nombre.equals("")) {
            System.out.print("Introduce un nombre: ");
            nombre = sc.nextLine();
        }

        // El menu se repite hasta que el usuario elige salir.
        while (!salir) {
            mostrarMenu();
            opcion = sc.nextInt();

            // Evita realizar calculos con un array vacio.
            if (opcion >= 2 && opcion <= 6 && puntos.length == 0) {
                System.out.println("Primero debes introducir las puntuaciones.");
            } else {
                switch (opcion) {
                    case 1:
                        puntos = introducirPuntuaciones(sc);
                        break;
                    case 2:
                        System.out.println("Media: " + calcularMedia(puntos));
                        break;
                    case 3:
                        System.out.println("Maximo: " + obtenerMaximo(puntos));
                        break;
                    case 4:
                        System.out.println("Minimo: " + obtenerMinimo(puntos));
                        break;
                    case 5:
                        mostrarPartidosSuperiores(sc, puntos);
                        break;
                    case 6:
                        mostrarResultados(sc, nombre, puntos);
                        break;
                    case 0:
                        salir = true;
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            }
        }
        System.out.println("Fin del programa.");
    }

    // Muestra las operaciones disponibles.
    public static void mostrarMenu() {
        System.out.println("\n=== CALCULADORA DE ESTADISTICAS DEPORTIVAS ===");
        System.out.println("1. Introducir puntuaciones");
        System.out.println("2. Calcular media de puntos");
        System.out.println("3. Mostrar puntuacion maxima");
        System.out.println("4. Mostrar puntuacion minima");
        System.out.println("5. Contar partidos por encima de una puntuacion");
        System.out.println("6. Mostrar todas las estadisticas");
        System.out.println("0. Salir");
        System.out.print("Introduce una opcion: ");
    }

    // Crea un array nuevo y guarda las puntuaciones de todos los partidos.
    public static int[] introducirPuntuaciones(Scanner sc) {
        System.out.print("Numero de partidos: ");
        int numeroPartidos = sc.nextInt();
        while (numeroPartidos <= 0) {
            System.out.print("Debe ser mayor que cero. Introduce otro numero: ");
            numeroPartidos = sc.nextInt();
        }

        int[] puntos = new int[numeroPartidos];
        for (int i = 0; i < puntos.length; i++) {
            System.out.print("Puntos del partido " + (i + 1) + ": ");
            puntos[i] = leerPuntos(sc);
        }
        System.out.println("Puntuaciones guardadas.");
        return puntos;
    }

    // Reutiliza la misma validación para puntuaciones y referencias.
    public static int leerPuntos(Scanner sc) {
        final int MINIMO_PUNTOS = 0;
        int valor = sc.nextInt();
        while (valor < MINIMO_PUNTOS) {
            System.out.print("No puede ser negativo. Introduce otro valor: ");
            valor = sc.nextInt();
        }
        return valor;
    }

    // Solicita la referencia y muestra el número de partidos que la superan.
    public static void mostrarPartidosSuperiores(Scanner sc, int[] puntos) {
        System.out.print("Introduce la puntuacion de referencia: ");
        int referencia = leerPuntos(sc);
        int contador = contarPartidosSuperiores(puntos, referencia);
        System.out.println("Partidos por encima de " + referencia + " puntos: " + contador);
    }

    // Reune los resultados de los métodos de cálculo.
    public static void mostrarResultados(Scanner sc, String nombre, int[] puntos) {
        System.out.println("\n=== RESULTADOS DE " + nombre + " ===");
        System.out.println("Partidos jugados: " + puntos.length);
        System.out.println("Media: " + calcularMedia(puntos));
        System.out.println("Maximo: " + obtenerMaximo(puntos));
        System.out.println("Minimo: " + obtenerMinimo(puntos));
        mostrarPartidosSuperiores(sc, puntos);
    }

    // Suma las puntuaciones y calcula la media de puntos por partido.
    public static double calcularMedia(int[] puntos) {
        double suma = 0;
        for (int i = 0; i < puntos.length; i++) {
            suma += puntos[i];
        }
        return suma / puntos.length;
    }

    // Parte de la primera puntuación y busca una mayor.
    public static int obtenerMaximo(int[] puntos) {
        int maximo = puntos[0];
        for (int i = 1; i < puntos.length; i++) {
            if (puntos[i] > maximo) {
                maximo = puntos[i];
            }
        }
        return maximo;
    }

    // Parte de la primera puntuación y busca una menor.
    public static int obtenerMinimo(int[] puntos) {
        int minimo = puntos[0];
        for (int i = 1; i < puntos.length; i++) {
            if (puntos[i] < minimo) {
                minimo = puntos[i];
            }
        }
        return minimo;
    }

    // Solo cuenta los partidos que superan la referencia, no los que la igualan.
    public static int contarPartidosSuperiores(int[] puntos, int referencia) {
        int contador = 0;
        for (int i = 0; i < puntos.length; i++) {
            if (puntos[i] > referencia) {
                contador++;
            }
        }
        return contador;
    }
}
