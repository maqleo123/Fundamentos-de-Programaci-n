import java.time.LocalDateTime;

public class Consumo {

    private LocalDateTime fecha;
    private double lecturaMedidor;
    private double litrosConsumidos;

    public Consumo(LocalDateTime fecha, double lecturaMedidor, double litrosConsumidos) {

        this.fecha = fecha;
        this.lecturaMedidor = lecturaMedidor;
        this.litrosConsumidos = litrosConsumidos;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public double getLecturaMedidor() {
        return lecturaMedidor;
    }

    public double getLitrosConsumidos() {
        return litrosConsumidos;
    }

    public String convertirTexto() {

        return fecha + ";" + lecturaMedidor + ";" + litrosConsumidos;
    }
}