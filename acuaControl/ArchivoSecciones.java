import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class ArchivoSecciones {

    private final String archivo = "consumo_secciones.txt";

    public void guardar(RegistroSeccion registro) {

        try (BufferedWriter buffer = new BufferedWriter(
                new FileWriter(archivo, true))) {

            buffer.write(registro.convertirTexto());
            buffer.newLine();

            System.out.println("Consumo de la seccion guardado.");

        } catch (IOException e) {

            System.out.println("Error al guardar el consumo.");
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<RegistroSeccion> cargar() {

        ArrayList<RegistroSeccion> lista = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                try {

                    String[] datos = linea.split(";");

                    LocalDateTime fecha = LocalDateTime.parse(datos[0]);

                    String seccion = datos[1];

                    double litros = Double.parseDouble(datos[2]);

                    lista.add(new RegistroSeccion(fecha, seccion, litros));

                } catch (Exception e) {

                    System.out.println("Registro incorrecto en las secciones.");
                }
            }

        } catch (FileNotFoundException e) {

            System.out.println("Base de datos de secciones creada.");

        } catch (IOException e) {

            System.out.println("Error al leer consumo_secciones.txt.");
        }

        return lista;
    }
}