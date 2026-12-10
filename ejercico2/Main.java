package ejercico2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("¿Cual es su nombre?");
        String nombre = sc.nextLine();
        System.out.println("¿Que producto desea comprar?");
        String producto = sc.nextLine();
        System.out.println("¿Cual es el precio del producto?");
        double precio = sc.nextDouble();
        System.out.println("¿Cuantos productos desea comprar?");
        int cantidad = sc.nextInt();

        double t = operaciones.subtotal(precio, cantidad);
        double d = operaciones.descuento(t);
        double i = operaciones.impuesto(t);
        double total = operaciones.total(t, d, i);

        operaciones.tiket(nombre, producto, precio, cantidad, t, d, i, total);
        sc.close();
    }
}
