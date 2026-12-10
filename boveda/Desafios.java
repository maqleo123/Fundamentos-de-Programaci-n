import java.util.Scanner;

public class Desafios {

    static Scanner sc = new Scanner(System.in);
    static int[] respuestas = { 0, 0, 0, 0, 0 };

    public static void presentarDesafio(int opc) {

        if (respuestas[opc - 1] == 1) {
            System.out.println("\nEste ejercicio ya ha sido completado.");
            System.out.println("Parte de la clave: " + puntuacion.clave[opc - 1]);
            System.out.println("Puntos obtenidos: 100");
            return;
        }

        switch (opc) {

            case 1:
                System.out.println("========= Desafio 1 =========");
                System.out.println("Encuentra el siguiente numero en la sucesion:");
                System.out.println("2, 6, 12, 20, 30, 42, _");
                System.out.print("Respuesta:");

                int r = sc.nextInt();
                validarRespuesta.validarE(opc, r);
                break;

            case 2:
                System.out.println("========= Desafio 2 =========");
                System.out.println("Encuentra un numero que cumpla con las siguientes condiciones:");
                System.out.println("* Es mayor que 20 y menor que 100");
                System.out.println("* Es divisible entre 2");
                System.out.println("* Al dividirlo entre 5 deja residuo 2");
                System.out.println("* La suma de sus digitos es 8");
                System.out.print("Respuesta:");

                int r2 = sc.nextInt();
                validarRespuesta.validarE(opc, r2);
                break;

            case 3:
                System.out.println("========= Desafio 3 =========");
                System.out.println("Un padre tiene actualmente el triple de la edad de su hijo.");
                System.out.println("Dentro de 12 años el padre tendrá el doble de la edad de su hijo.");
                System.out.println("Qué edad tienen actualmente el padre y el hijo?");

                System.out.print("Edad del padre: ");
                int padre = sc.nextInt();

                System.out.print("Edad del hijo: ");
                int hijo = sc.nextInt();

                validarRespuesta.validarE(opc, padre, hijo);
                break;

            case 4:
                System.out.println("========= Desafio 4 =========");
                System.out.println("Encuentra el numero de tres cifras que cumpla:");
                System.out.println("* La cifra de las centenas es el doble de la cifra de las unidades");
                System.out.println("* La cifra de las decenas es 3 unidades mayor que la de las unidades");
                System.out.println("* La suma de las tres cifras es 15");
                System.out.print("Respuesta:");

                int r4 = sc.nextInt();
                validarRespuesta.validarE(opc, r4);
                break;

            case 5:
                System.out.println("========= Desafio 5 =========");
                System.out.println("Una persona tiene 20 monedas algunas de $5 y otras de $10");
                System.out.println("En total tiene $140 Cuantas monedas tiene de cada denominación?");

                System.out.print("Monedas de $5: ");
                int cinco = sc.nextInt();

                System.out.print("Monedas de $10: ");
                int diez = sc.nextInt();

                validarRespuesta.validarE(opc, cinco, diez);
                break;

            default:
                System.out.println("Opcion invalida.");
                break;
        }
    }
}