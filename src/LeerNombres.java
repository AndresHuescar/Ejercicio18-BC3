import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerNombres {

    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader("nombres.txt"))) {

            String linea;

            // Leo el archivo línea por línea
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            // Manejo de errores de lectura
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
