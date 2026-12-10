package ejercico2;

import java.text.DecimalFormat;

public class operaciones {
    static DecimalFormat df = new DecimalFormat("#.00");

    public static double subtotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    public static double descuento(double subtotal) {
        return subtotal * 0.15;
    }

    public static double impuesto(double subtotal) {
        return subtotal * 0.16;
    }

    public static double total(double subtotal, double descuento, double impuesto) {
        return subtotal - descuento + impuesto;
    }

    public static void tiket(String nombre, String producto, double precio, int cantidad, double subtotal,
            double descuento, double impuesto, double total) {
        System.out.println("\n\n\nTiket de compra");
        System.out.println("==================================");
        System.out.println("Nombre del cliente: " + nombre);
        System.out.println("Producto: " + producto);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + df.format(subtotal));
        System.out.println("Descuento: " + df.format(descuento));
        System.out.println("Impuesto: " + df.format(impuesto));
        System.out.println("==================================");
        System.out.println("Total a pagar: " + df.format(total));
    }
}
