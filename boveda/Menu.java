import java.util.Scanner;

public class Menu {
    public static void mostrarMenu() {
        Scanner sc = new Scanner(System.in);
        int opc = 0;
        do {
            System.out.println("\n\n");
            System.out.println("====== Bienvenido  a la boveda ======");
            puntuacion.progreso();
            System.out.println("1. Desafio1");
            System.out.println("2. Desafio2");
            System.out.println("3. Desafio3");
            System.out.println("4. Desafio4");
            System.out.println("5. Desafio5");
            System.out.println("6. Consultar Puntuacion");
            System.out.println("7. Abrir boveda");
            System.out.println("8. Salir");
            System.out.println("======================================");
            System.out.println("Ingresa una opcion");
            opc = sc.nextInt();
            opc = validarRespuesta.validar(opc);

            switch (opc) {
                case 1:
                    Desafios.presentarDesafio(opc);
                    break;
                case 2:
                    Desafios.presentarDesafio(opc);
                    break;
                case 3:
                    Desafios.presentarDesafio(opc);
                    break;
                case 4:
                    Desafios.presentarDesafio(opc);
                    break;
                case 5:
                    Desafios.presentarDesafio(opc);
                    break;
                case 6:
                    puntuacion.progreso();
                    break;
                case 7:
                    puntuacion.verificarClave();
                    break;
                case 8:
                    System.out.println("Asta pronto :)");
                    break;

                default:
                    System.out.println("Opcion no valida intenta de nuevo..");
                    break;
            }

        } while (opc != 8);

        sc.close();
    }
}
