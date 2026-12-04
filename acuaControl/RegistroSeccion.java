import java.time.LocalDateTime;

public class RegistroSeccion {

    private LocalDateTime fecha;
    private String seccion;
    private double litros;

    public RegistroSeccion(LocalDateTime fecha, String seccion, double litros) {

        this.fecha = fecha;
        this.seccion = seccion;
        this.litros = litros;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getSeccion() {
        return seccion;
    }

    public double getLitros() {
        return litros;
    }

    public String convertirTexto() {

        return fecha + ";" + seccion + ";" + litros;
    }
}