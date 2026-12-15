package infraestructura;

import dominio.Medicina;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

public class MedicinaRepositorioJSON {
	//atributos
	private String nombreArchivo;

	//constructor
	public MedicinaRepositorioJSON(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	//metodos
	public List<Medicina> getAll() {
		try {
			String contenido = Files.readString(Path.of(nombreArchivo));
			JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
			List<Medicina> lista = new ArrayList<>();

			for (JsonElement fila : datos) {
				JsonObject campos = fila.getAsJsonObject();
				String codigo = campos.get("codigo").getAsString();
				String nombre = campos.get("nombre").getAsString();
				String cantidad = campos.get("cantidad").getAsString();
				String precio = campos.get("precio").getAsString();
				String laboratorio = campos.get("laboratorio").getAsString();

				Medicina medicina = new Medicina(codigo, nombre, cantidad, precio, laboratorio);
				lista.add(medicina);
			}
			return lista;
		}
		catch (Exception e) {
			throw new RuntimeException("Error lectura archivo JSON: ", e);
		}
	}
}