import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class ArchivoConsumos {

    private final String archivo = "consumos.txt";

    public void guardar(Consumo consumo) {

        try (BufferedWriter buffer = new BufferedWriter(
                new FileWriter(archivo, true))) {

            buffer.write(consumo.convertirTexto());
            buffer.newLine();

            System.out.println("Lectura guardada correctamente.");

        } catch (IOException e) {

            System.out.println("Error al guardar la lectura.");
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<Consumo> cargar() {

        ArrayList<Consumo> lista = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                try {

                    String[] datos = linea.split(";");

                    LocalDateTime fecha = LocalDateTime.parse(datos[0]);

                    double lectura = Double.parseDouble(datos[1]);

                    double litros = Double.parseDouble(datos[2]);

                    lista.add(new Consumo(fecha, lectura, litros));

                } catch (Exception e) {

                    System.out.println("Registro incorrecto en consumos.txt.");
                }
            }

        } catch (FileNotFoundException e) {

            System.out.println("Base de datos general creada.");

        } catch (IOException e) {

            System.out.println("Error al leer consumos.txt.");
        }

        return lista;
    }
}