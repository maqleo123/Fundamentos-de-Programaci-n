import java.util.Scanner;

public class puntuacion {

    static Scanner sc = new Scanner(System.in);

    static int progreso = 0;
    static int puntos = 0;

    static String[] clave = { "4", "2", "7", "1", "9" };

    public static void calcularPuntuacion() {

        progreso = 0;

        for (int i = 0; i < Desafios.respuestas.length; i++) {

            if (Desafios.respuestas[i] == 1) {
                progreso++;
            }
        }

        puntos = progreso * 100;
    }

    public static void progreso() {

        calcularPuntuacion();

        System.out.println("Progreso: " + progreso + "/5");
        System.out.println("Puntuacion: " + puntos);
    }

    public static void generarClave(int opc) {

        System.out.println("\n========= RECOMPENSA =========");
        System.out.println("Has ganado 100 puntos.");
        System.out.println("Parte de la clave: " + clave[opc - 1]);
        System.out.println("=============================");

        if (progreso == 5) {
            System.out.println("Has completado todos los desafios.");
            System.out.println("Ya puedes abrir la boveda.");
        }
    }

    public static String generarClave() {

        String claveCompleta = "";

        for (int i = 0; i < clave.length; i++) {
            claveCompleta += clave[i];
        }

        return claveCompleta;
    }

    public static void verificarClave() {

        calcularPuntuacion();

        if (progreso == 5) {

            System.out.println("\n========= BOVEDA =========");
            System.out.println("Ingresa la clave completa:");
            System.out.print("Clave: ");

            String respuesta = sc.next();

            if (respuesta.equals(generarClave())) {

                System.out.println("\nClave correcta.");
                System.out.println("BOVEDA ABIERTA.");
                mostrarResultados();

            } else {

                System.out.println("\nClave incorrecta.");
                System.out.println("Intenta nuevamente.");
            }

        } else {

            System.out.println("\nNo puedes abrir la boveda.");
            System.out.println("Debes completar todos los desafios.");
            progreso();
        }
    }

    public static void mostrarResultados() {

        calcularPuntuacion();

        System.out.println("\n========= RESULTADOS =========");
        System.out.println("Desafios completados: " + progreso + "/5");
        System.out.println("Puntuacion total: " + puntos + "/500");

        System.out.println("\nPartes de la clave:");

        for (int i = 0; i < clave.length; i++) {

            if (Desafios.respuestas[i] == 1) {
                System.out.println("Desafio " + (i + 1) + ": " + clave[i]);
            } else {
                System.out.println("Desafio " + (i + 1) + ": Bloqueado");
            }
        }

        System.out.println("=============================");
    }
}