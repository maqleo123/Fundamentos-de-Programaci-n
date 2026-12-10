package tema5areas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Selecciona una opcion:");
        System.out.println("1. Calcular área de un cuadrado");
        System.out.println("2. Calcular área de un triángulo");
        System.out.println("3. Calcular área de un rectángulo");
        int opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Introduce el lado del cuadrado:");
                double lado = sc.nextDouble();
                System.out.println("El área del cuadrado es: " + areas.cuadrado(lado));
                break;
            case 2:
                System.out.println("Introduce la base del triángulo:");
                double base = sc.nextDouble();
                System.out.println("Introduce la altura del triángulo:");
                double altura = sc.nextDouble();
                System.out.println("El área del triángulo es: " + areas.triangulo(base, altura));
                break;
            case 3:
                System.out.println("Introduce la base del rectángulo:");
                double baseRectangulo = sc.nextDouble();
                System.out.println("Introduce la altura del rectángulo:");
                double alturaRectangulo = sc.nextDouble();
                System.out.println("El área del rectángulo es: " + areas.rectangulo(baseRectangulo, alturaRectangulo));
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
        sc.close();
    }
}
