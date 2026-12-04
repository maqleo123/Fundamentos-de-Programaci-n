import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;

public class Main {

    static Scanner entrada = new Scanner(System.in);

    static ArchivoConsumos archivo = new ArchivoConsumos();

    static ArchivoSecciones archivoSecciones = new ArchivoSecciones();

    static ArrayList<Consumo> historial = archivo.cargar();

    static ArrayList<RegistroSeccion> secciones = archivoSecciones.cargar();

    static MonitorAgua monitor = new MonitorAgua(historial, secciones);

    public static void main(String[] args) {

        int opcion;

        System.out.println("======================================");
        System.out.println("           AQUAMONITOR");
        System.out.println("     CONTROL DE CONSUMO DE AGUA");
        System.out.println("======================================");

        do {

            System.out.println("\n============== MENU PRINCIPAL ==============");
            System.out.println("1. Registrar lectura del medidor general");
            System.out.println("2. Registrar consumo por seccion");
            System.out.println("3. Consultar resumen general");
            System.out.println("4. Consultar historial de secciones");
            System.out.println("5. Mostrar grafica de consumo");
            System.out.println("6. Consultar alertas");
            System.out.println("7. Configurar limite diario");
            System.out.println("8. Salir");
            System.out.println("============================================");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {

                case 1:
                    registrarMedidor();
                    break;

                case 2:
                    registrarSeccion();
                    break;

                case 3:
                    monitor.mostrarResumen();
                    break;

                case 4:
                    monitor.mostrarHistorial();
                    break;

                case 5:
                    monitor.mostrarGrafica();
                    break;

                case 6:
                    monitor.mostrarAlertas();
                    break;

                case 7:
                    configurarLimite();
                    break;

                case 8:
                    System.out.println("\nCerrando AquaMonitor...");
                    System.out.println("Hasta pronto.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 8);

        entrada.close();
    }

    public static void registrarMedidor() {

        System.out.println("\n======= MEDIDOR GENERAL =======");

        double lectura = leerDecimal(
                "Introduce la lectura actual del medidor en litros: ");

        double anterior = monitor.obtenerUltimaLectura();

        if (anterior != -1 && lectura < anterior) {

            System.out.println("ERROR: La lectura no puede ser menor");
            System.out.println("que la lectura anterior.");

            return;
        }

        double consumo = 0;

        if (anterior == -1) {

            System.out.println("Primera lectura registrada.");
            System.out.println("Se utilizara como lectura inicial.");

        } else {

            consumo = lectura - anterior;
        }

        Consumo nuevo = new Consumo(
                LocalDateTime.now(),
                lectura,
                consumo);

        archivo.guardar(nuevo);

        historial.add(nuevo);

        System.out.println("\nLectura actual: " + lectura + " litros");

        System.out.println("Consumo desde la lectura anterior: "
                + consumo + " litros");

        monitor.mostrarAlertas();
    }

    public static void registrarSeccion() {

        System.out.println("\n======= CONSUMO POR SECCION =======");

        System.out.println("1. Banos");
        System.out.println("2. Cocina");
        System.out.println("3. Lavanderia");
        System.out.println("4. Jardin");
        System.out.println("5. Otros");

        int opcion = leerEntero("Selecciona una seccion: ");

        String nombre;

        switch (opcion) {

            case 1:
                nombre = "Banos";
                break;

            case 2:
                nombre = "Cocina";
                break;

            case 3:
                nombre = "Lavanderia";
                break;

            case 4:
                nombre = "Jardin";
                break;

            case 5:
                nombre = "Otros";
                break;

            default:
                System.out.println("Seccion incorrecta.");
                return;
        }

        double litros = leerDecimal(
                "Introduce los litros consumidos en esta seccion: ");

        if (litros <= 0) {

            System.out.println("El consumo debe ser mayor que cero.");

            return;
        }

        RegistroSeccion nuevo = new RegistroSeccion(
                LocalDateTime.now(),
                nombre,
                litros);

        archivoSecciones.guardar(nuevo);

        secciones.add(nuevo);

        System.out.println("\nRegistro completado.");

        System.out.println("Seccion: " + nombre);

        System.out.println("Consumo: " + litros + " litros");

        System.out.println("Consumo total de esta seccion hoy: "
                + monitor.calcularConsumoSeccion(nombre) + " litros");
    }

    public static void configurarLimite() {

        System.out.println("\n======= CONFIGURAR LIMITE =======");

        double limite = leerDecimal(
                "Introduce el limite diario en litros: ");

        if (limite <= 0) {

            System.out.println("El limite debe ser mayor que cero.");

            return;
        }

        monitor.cambiarLimite(limite);
    }

    public static int leerEntero(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);

                int numero = Integer.parseInt(entrada.nextLine());

                return numero;

            } catch (NumberFormatException e) {

                System.out.println("ERROR: Introduce un numero entero.");
            }
        }
    }

    public static double leerDecimal(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);

                String texto = entrada.nextLine().trim().replace(",", ".");

                double numero = Double.parseDouble(texto);

                if (Double.isNaN(numero) || Double.isInfinite(numero)) {

                    System.out.println("Introduce un numero valido.");

                } else if (numero < 0) {

                    System.out.println("No se permiten numeros negativos.");

                } else {

                    return numero;
                }

            } catch (NumberFormatException e) {

                System.out.println("ERROR: Introduce solamente numeros.");
            }
        }
    }
}