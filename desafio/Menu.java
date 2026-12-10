public class Menu {

    public static void mostrarMenu() {
        Estadisticas estadisticas = new Estadisticas();
        Mision mision = new Mision(estadisticas);
        int opcion = 0;

        while (opcion != 3) {
            imprimirOpciones();
            opcion = Entrada.leerEntero("Elige una opción: ");

            if (opcion == 1) {
                mision.iniciar();
            } else if (opcion == 2) {
                estadisticas.mostrar();
            } else if (opcion == 3) {
                System.out.println("\nSaliendo del sistema... ¡Hasta pronto, agente!");
            } else {
                System.out.println("\nOpción no válida. Elige 1, 2 o 3.");
            }
        }

        Entrada.cerrar();
    }

    private static void imprimirOpciones() {
        System.out.println("\n==============================");
        System.out.println("   MISIÓN: CONTRASEÑA SECRETA");
        System.out.println("==============================");
        System.out.println("1. Iniciar misión");
        System.out.println("2. Consultar intentos");
        System.out.println("3. Salir del sistema");
        System.out.println("==============================");
    }
}