package gasp;

import gasp.ModeloRestaurante.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppLeerJson {

    private static final Path RUTA_JSON = Path.of("src/main/java/gasp/Restaurante.json");

    public static void main(String[] args) throws Exception {
        if (!Files.exists(RUTA_JSON)) {
            System.out.println("No existe el archivo: " + RUTA_JSON.toAbsolutePath());
            return;
        }

        String contenido = Files.readString(RUTA_JSON, StandardCharsets.UTF_8);
        SistemaRestaurante sistema = new SistemaRestaurante();

        cargarEmpleados(contenido, sistema);
        cargarMesas(contenido, sistema);
        cargarClientes(contenido, sistema);
        cargarProductos(contenido, sistema);
        cargarPedidos(contenido, sistema);
        cargarCocinas(contenido, sistema);
        cargarComandas(contenido, sistema);
        cargarDetallesComanda(contenido, sistema);
        cargarReservas(contenido, sistema);

        try (Scanner scanner = new Scanner(System.in)) {
            int opcion;
            do {
                imprimirMenu();
                System.out.print("Elige una opcion (0 para salir): ");
                while (!scanner.hasNextInt()) {
                    System.out.print("Por favor ingresa un numero valido: ");
                    scanner.next();
                }
                opcion = scanner.nextInt();
                System.out.println();

                switch (opcion) {
                    case 1 -> mostrarLista("EMPLEADOS", sistema.getEmpleados());
                    case 2 -> mostrarLista("MESAS", sistema.getMesas());
                    case 3 -> mostrarLista("CLIENTES", sistema.getClientes());
                    case 4 -> mostrarLista("PRODUCTOS", sistema.getProductos());
                    case 5 -> mostrarLista("PEDIDOS", sistema.getPedidos());
                    case 6 -> mostrarLista("COCINAS", sistema.getCocinas());
                    case 7 -> mostrarLista("COMANDAS", sistema.getComandas());
                    case 8 -> mostrarLista("DETALLE DE COMANDA", sistema.getDetallesComanda());
                    case 9 -> mostrarLista("RESERVAS", sistema.getReservas());
                    case 10 -> imprimirResumenGeneral(sistema);
                    case 0 -> System.out.println("Saliendo del visor...");
                    default -> System.out.println("Opcion no valida. Intenta de nuevo.\n");
                }
            } while (opcion != 0);
        }
    }

    private static void imprimirMenu() {
        System.out.println("==========================================");
        System.out.println("       VISOR DE DATOS - RESTAURANTE");
        System.out.println("==========================================");
        System.out.println("1. Ver Empleados");
        System.out.println("2. Ver Mesas");
        System.out.println("3. Ver Clientes");
        System.out.println("4. Ver Productos");
        System.out.println("5. Ver Pedidos");
        System.out.println("6. Ver Cocinas");
        System.out.println("7. Ver Comandas");
        System.out.println("8. Ver Detalle_Comanda");
        System.out.println("9. Ver Reservas");
        System.out.println("10. Ver resumen general (totales)");
        System.out.println("0. Salir");
        System.out.println("==========================================");
    }

    private static <T> void mostrarLista(String titulo, List<T> elementos) {
        System.out.println("--- " + titulo + " (" + elementos.size() + ") ---");
        if (elementos.isEmpty()) {
            System.out.println("No hay registros.");
        } else {
            for (int i = 0; i < elementos.size(); i++) {
                System.out.println((i + 1) + ". " + elementos.get(i));
            }
        }
        System.out.println();
    }

    private static void imprimirResumenGeneral(SistemaRestaurante sistema) {
        System.out.println("--- RESUMEN GENERAL ---");
        System.out.println("Empleados:        " + sistema.getEmpleados().size());
        System.out.println("Mesas:            " + sistema.getMesas().size());
        System.out.println("Clientes:         " + sistema.getClientes().size());
        System.out.println("Productos:        " + sistema.getProductos().size());
        System.out.println("Pedidos:          " + sistema.getPedidos().size());
        System.out.println("Cocinas:          " + sistema.getCocinas().size());
        System.out.println("Comandas:         " + sistema.getComandas().size());
        System.out.println("Detalle_Comanda:  " + sistema.getDetallesComanda().size());
        System.out.println("Reservas:         " + sistema.getReservas().size());
        System.out.println();
    }

    private static void cargarEmpleados(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Empleado\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getEmpleados().add(new Empleado(
                leerEntero(obj, "id_empleado"),
                leerTexto(obj, "nombres"),
                leerTexto(obj, "apellidos"),
                leerTexto(obj, "telefono"),
                leerTexto(obj, "cargo"),
                leerTexto(obj, "usuario"),
                leerTexto(obj, "estado")
            ));
        }
    }

    private static void cargarMesas(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Mesa\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getMesas().add(new Mesa(
                leerEntero(obj, "id_mesa"),
                leerEntero(obj, "numero_mesa"),
                leerEntero(obj, "capacidad"),
                leerTexto(obj, "ubicacion"),
                leerTexto(obj, "estado")
            ));
        }
    }

    private static void cargarClientes(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Cliente\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getClientes().add(new Cliente(
                leerEntero(obj, "id_cliente"),
                leerTexto(obj, "nombres"),
                leerTexto(obj, "apellidos"),
                leerTexto(obj, "telefono"),
                leerTexto(obj, "correo")
            ));
        }
    }

    private static void cargarProductos(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Producto\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getProductos().add(new Producto(
                leerEntero(obj, "id_producto"),
                leerTexto(obj, "nombre"),
                leerTexto(obj, "descripcion"),
                leerTexto(obj, "categoria"),
                leerBooleano(obj, "disponibilidad")
            ));
        }
    }

    private static void cargarPedidos(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Pedido\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getPedidos().add(new Pedido(
                leerEntero(obj, "id_pedido"),
                leerEntero(obj, "id_cliente"),
                leerEntero(obj, "id_empleado"),
                leerEntero(obj, "id_mesa"),
                LocalDateTime.parse(leerTexto(obj, "fecha_pedido")),
                leerTexto(obj, "estado_pedido")
            ));
        }
    }

    private static void cargarCocinas(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Cocina\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getCocinas().add(new Cocina(
                leerEntero(obj, "id_cocina"),
                leerTexto(obj, "nombre"),
                leerTexto(obj, "descripcion"),
                leerTexto(obj, "estado")
            ));
        }
    }

    private static void cargarComandas(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Comanda\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getComandas().add(new Comanda(
                leerEntero(obj, "id_comanda"),
                leerEntero(obj, "id_pedido"),
                leerEntero(obj, "id_cocina"),
                LocalDateTime.parse(leerTexto(obj, "fecha_envio")),
                leerTexto(obj, "estado_comanda"),
                leerTexto(obj, "observaciones")
            ));
        }
    }

    private static void cargarDetallesComanda(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Detalle_Comanda\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getDetallesComanda().add(new DetalleComanda(
                leerEntero(obj, "id_detalle"),
                leerEntero(obj, "id_comanda"),
                leerEntero(obj, "id_producto"),
                leerEntero(obj, "cantidad"),
                leerTexto(obj, "observaciones")
            ));
        }
    }

    private static void cargarReservas(String json, SistemaRestaurante sistema) {
        String bloque = extraerBloque(json, "\"Reserva\"");
        for (String obj : separarObjetos(bloque)) {
            sistema.getReservas().add(new Reserva(
                leerEntero(obj, "id_reserva"),
                leerEntero(obj, "id_cliente"),
                leerEntero(obj, "id_mesa"),
                LocalDateTime.parse(leerTexto(obj, "fecha_reserva")),
                leerEntero(obj, "numero_personas"),
                leerTexto(obj, "estado_reserva"),
                leerTexto(obj, "observaciones")
            ));
        }
    }

    private static String extraerBloque(String json, String clave) {
        int idxClave = json.indexOf(clave);
        if (idxClave == -1) return "[]";
        int inicio = json.indexOf('[', idxClave);
        int fin = json.indexOf(']', inicio);
        if (inicio == -1 || fin == -1) return "[]";
        return json.substring(inicio + 1, fin);
    }

    private static List<String> separarObjetos(String bloque) {
        List<String> objetos = new ArrayList<>();
        int inicio = -1;
        int nivel = 0;
        for (int i = 0; i < bloque.length(); i++) {
            char c = bloque.charAt(i);
            if (c == '{') {
                if (nivel == 0) inicio = i;
                nivel++;
            } else if (c == '}') {
                nivel--;
                if (nivel == 0 && inicio != -1) {
                    objetos.add(bloque.substring(inicio, i + 1));
                    inicio = -1;
                }
            }
        }
        return objetos;
    }

    private static String leerTexto(String obj, String campo) {
        String patron = "\"" + campo + "\"";
        int idx = obj.indexOf(patron);
        if (idx == -1) return "";
        int dosPuntos = obj.indexOf(':', idx + patron.length());
        int primeraComilla = obj.indexOf('"', dosPuntos + 1);
        int segundaComilla = obj.indexOf('"', primeraComilla + 1);
        return obj.substring(primeraComilla + 1, segundaComilla);
    }

    private static int leerEntero(String obj, String campo) {
        String patron = "\"" + campo + "\"";
        int idx = obj.indexOf(patron);
        if (idx == -1) return 0;
        int dosPuntos = obj.indexOf(':', idx + patron.length());
        int fin = dosPuntos + 1;
        while (fin < obj.length() && !Character.isDigit(obj.charAt(fin)) && obj.charAt(fin) != '-') {
            fin++;
        }
        int inicioNum = fin;
        while (fin < obj.length() && (Character.isDigit(obj.charAt(fin)) || obj.charAt(fin) == '-')) {
            fin++;
        }
        return Integer.parseInt(obj.substring(inicioNum, fin));
    }

    private static boolean leerBooleano(String obj, String campo) {
        String patron = "\"" + campo + "\"";
        int idx = obj.indexOf(patron);
        if (idx == -1) return false;
        int dosPuntos = obj.indexOf(':', idx + patron.length());
        int fin = dosPuntos + 1;
        while (fin < obj.length() && Character.isWhitespace(obj.charAt(fin))) {
            fin++;
        }
        int inicioBool = fin;
        while (fin < obj.length() && Character.isLetter(obj.charAt(fin))) {
            fin++;
        }
        return Boolean.parseBoolean(obj.substring(inicioBool, fin));
    }
}