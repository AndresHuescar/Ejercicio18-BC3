import java.io.FileWriter;
import java.io.IOException;

public class EscribirNombres {

    public static void main(String[] args) {

        // Intento crear y abrir el archivo "nombres.txt" para escribir en él
        // Uso try-with-resources para que el archivo se cierre automáticamente
        try (FileWriter writer = new FileWriter("nombres.txt")) {

            // Escribo varios nombres en el archivo, cada uno en una línea diferente
            writer.write("Ana\n");
            writer.write("Luis\n");
            writer.write("María\n");
            writer.write("Carlos\n");

            // Muestro un mensaje indicando que todo ha salido bien
            System.out.println("Nombres escritos correctamente en el archivo.");

        } catch (IOException e) {

            // Si ocurre un error al escribir el archivo, lo capturo
            // Muestro el mensaje de error para saber qué ha ocurrido
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
}
