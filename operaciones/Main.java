package operaciones;

import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int a = scanner.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int b = scanner.nextInt();
        System.out.println("¿Qué operación desea realizar?");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("La suma es: " + operacion.suma(a, b));
                break;
            case 2:
                System.out.println("La resta es: " + operacion.resta(a, b));
                break;
            case 3:
                System.out.println("La multiplicación es: " + operacion.multiplicacion(a, b));
                break;
            case 4:
                try {
                    System.out.println("La división es: " + operacion.division(a, b));
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                break;
            default:
                System.out.println("Opción no válida.");
        }

        scanner.close();
    }

}