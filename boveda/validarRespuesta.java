import java.util.Scanner;

public class validarRespuesta {

    static Scanner sc = new Scanner(System.in);

    public static int validar(int opc) {

        while (opc < 1 || opc > 8) {
            System.out.println("La opcion ingresada es invalida, intente de nuevo...");
            System.out.print("Opcion: ");
            opc = sc.nextInt();
        }

        return opc;
    }

    public static void validarE(int opc, int r) {

        int correcta = 0;

        switch (opc) {

            case 1:
                correcta = 56;
                break;

            case 2:
                correcta = 62;
                break;

            case 4:
                correcta = 663;
                break;
        }

        if (r == correcta) {

            System.out.println("\nRespuesta correcta.");

            Desafios.respuestas[opc - 1] = 1;

            puntuacion.calcularPuntuacion();
            puntuacion.generarClave(opc);

        } else {

            System.out.println("\nRespuesta incorrecta.");

            preguntarReintento(opc);
        }
    }

    public static void validarE(int opc, int r1, int r2) {

        boolean correcta = false;

        if (opc == 3) {

            if (r1 == 36 && r2 == 12) {
                correcta = true;
            }

        } else if (opc == 5) {

            if (r1 == 12 && r2 == 8) {
                correcta = true;
            }
        }

        if (correcta) {

            System.out.println("\nRespuesta correcta.");

            Desafios.respuestas[opc - 1] = 1;

            puntuacion.calcularPuntuacion();
            puntuacion.generarClave(opc);

        } else {

            System.out.println("\nRespuesta incorrecta.");

            preguntarReintento(opc);
        }
    }

    public static void preguntarReintento(int opc) {

        int opcion;

        System.out.println("\n¿Deseas intentar nuevamente?");
        System.out.println("1. Si");
        System.out.println("2. Regresar al menu");
        System.out.print("Selecciona una opcion: ");

        opcion = sc.nextInt();

        while (opcion < 1 || opcion > 2) {

            System.out.println("Opcion invalida.");
            System.out.print("Selecciona 1 o 2: ");

            opcion = sc.nextInt();
        }

        if (opcion == 1) {

            Desafios.presentarDesafio(opc);

        } else {

            System.out.println("Regresando al menu...");
        }
    }
}