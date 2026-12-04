import java.util.ArrayList;
import java.time.LocalDate;

public class MonitorAgua {

    private ArrayList<Consumo> historial;
    private ArrayList<RegistroSeccion> secciones;

    private double limiteDiario = 500;

    public MonitorAgua(ArrayList<Consumo> historial,
            ArrayList<RegistroSeccion> secciones) {

        this.historial = historial;
        this.secciones = secciones;
    }

    public double calcularConsumoDiario() {

        double total = 0;

        LocalDate hoy = LocalDate.now();

        for (Consumo c : historial) {

            if (c.getFecha().toLocalDate().equals(hoy)) {

                total += c.getLitrosConsumidos();
            }
        }

        return total;
    }

    public double calcularConsumoSemanal() {

        double total = 0;

        LocalDate hoy = LocalDate.now();

        for (Consumo c : historial) {

            LocalDate fecha = c.getFecha().toLocalDate();

            if (!fecha.isBefore(hoy.minusDays(6))
                    && !fecha.isAfter(hoy)) {

                total += c.getLitrosConsumidos();
            }
        }

        return total;
    }

    public double calcularConsumoSeccion(String nombre) {

        double total = 0;

        LocalDate hoy = LocalDate.now();

        for (RegistroSeccion r : secciones) {

            if (r.getSeccion().equalsIgnoreCase(nombre)
                    && r.getFecha().toLocalDate().equals(hoy)) {

                total += r.getLitros();
            }
        }

        return total;
    }

    public void mostrarResumen() {

        System.out.println("\n========== RESUMEN GENERAL ==========");

        System.out.println("Consumo del medidor hoy: "
                + calcularConsumoDiario() + " litros");

        System.out.println("Consumo de los ultimos 7 dias: "
                + calcularConsumoSemanal() + " litros");

        System.out.println("\n======= CONSUMO POR SECCIONES =======");

        String[] nombres = {
                "Banos", "Cocina", "Lavanderia", "Jardin", "Otros"
        };

        double totalSecciones = 0;

        for (String nombre : nombres) {

            double consumo = calcularConsumoSeccion(nombre);

            totalSecciones += consumo;

            System.out.println(nombre + ": " + consumo + " litros");
        }

        System.out.println("-------------------------------------");

        System.out.println("Total estimado por secciones: "
                + totalSecciones + " litros");

        System.out.println("=====================================");
    }

    public void mostrarAlertas() {

        double consumo = calcularConsumoDiario();

        System.out.println("\n========== ALERTAS ==========");

        if (consumo >= limiteDiario) {

            System.out.println("ALERTA: Se supero el limite diario.");

            System.out.println("Consumo actual: " + consumo + " litros");

        } else if (consumo >= limiteDiario * 0.80) {

            System.out.println("ADVERTENCIA: Consumo elevado.");

            System.out.println("Estas cerca del limite diario.");

        } else {

            System.out.println("Consumo normal.");

            System.out.println("No existen alertas.");
        }

        System.out.println("=============================");
    }

    public void mostrarGrafica() {

        System.out.println("\n======= GRAFICA DE CONSUMO =======");

        String[] nombres = {
                "Banos", "Cocina", "Lavanderia", "Jardin", "Otros"
        };

        double mayor = 0;

        for (String nombre : nombres) {

            double consumo = calcularConsumoSeccion(nombre);

            if (consumo > mayor) {
                mayor = consumo;
            }
        }

        for (String nombre : nombres) {

            double consumo = calcularConsumoSeccion(nombre);

            int barras = 0;

            if (mayor > 0) {

                barras = (int) (consumo / mayor * 25);
            }

            System.out.printf("%-12s | ", nombre);

            for (int i = 0; i < barras; i++) {

                System.out.print("#");
            }

            System.out.println(" " + consumo + " L");
        }

        System.out.println("==================================");
    }

    public void mostrarHistorial() {

        System.out.println("\n======= HISTORIAL POR SECCIONES =======");

        if (secciones.isEmpty()) {

            System.out.println("No hay registros.");

            return;
        }

        for (RegistroSeccion r : secciones) {

            System.out.println("--------------------------------");

            System.out.println("Fecha: " + r.getFecha());

            System.out.println("Seccion: " + r.getSeccion());

            System.out.println("Consumo: " + r.getLitros() + " litros");
        }

        System.out.println("======================================");
    }

    public double obtenerUltimaLectura() {

        if (historial.isEmpty()) {

            return -1;
        }

        return historial.get(historial.size() - 1).getLecturaMedidor();
    }

    public void cambiarLimite(double limite) {

        limiteDiario = limite;

        System.out.println("Limite diario actualizado.");
    }
}