package gasp;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class AppLeerJson {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== SISTEMA RESTAURANTE =====");
            System.out.println("1. Ver JSON completo");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    mostrarJson();
                    break;

                case 2:
                    System.out.println("Saliendo...");
                    return;

                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public static void mostrarJson() {

    try {

        String contenido = Files.readString(
                Paths.get("src/main/java/gasp/restaurante.json"));

        System.out.println(contenido);

    } catch (Exception e) {

        System.out.println("Error: " + e.getMessage());

    }
}
}