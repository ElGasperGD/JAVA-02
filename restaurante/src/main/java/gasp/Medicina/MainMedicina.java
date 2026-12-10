import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MainMedicina {
    public static void main(String[] args) {

        try {
            String nombreArchivo = "Datos.txt";

            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            int contador = 0;

            for (String linea : datos) {

                contador++;

                String[] campos = linea.split(";");

                String codigo = campos[0];
                String nombre = campos[1];
                String laboratorio = campos[2];
                int cantidad = Integer.parseInt(campos[3]);
                double precio = Double.parseDouble(campos[4]);

                Medicina med = new Medicina(
                    codigo,
                    nombre,
                    laboratorio,
                    cantidad,
                    precio
                );

                System.out.println(
                    contador + " - " +
                    med.getCodigo() + " : " +
                    med.getMedicina() + " " +
                    med.getLaboratorio()
                );
            }

        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
        }
    }
}