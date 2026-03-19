package hoja6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ControladorTienda {
    private Map<String, String> inventarioGeneral;
    private Map<String, Integer> coleccionUsuario;

    public ControladorTienda(int tipoMapa) {
        MapFactory<String, String> stringFactory = new MapFactory<>();
        MapFactory<String, Integer> integerFactory = new MapFactory<>();

        this.inventarioGeneral = stringFactory.getMap(tipoMapa);
        this.coleccionUsuario = integerFactory.getMap(tipoMapa);
    }

    public void cargarInventario(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // El archivo separa por "|" y hay líneas con productos vacíos que debemos
                // omitir
                String[] partes = linea.split("\\|");
                if (partes.length == 2 && !partes[1].trim().isEmpty()) {
                    String categoria = partes[0].trim();
                    String producto = partes[1].trim();
                    inventarioGeneral.put(producto, categoria);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Operación 1: Agregar producto a la colección del usuario
    public void agregarProductoUsuario(String producto) {
        if (inventarioGeneral.containsKey(producto)) {
            coleccionUsuario.put(producto, coleccionUsuario.getOrDefault(producto, 0) + 1);
            System.out.println("Producto agregado con éxito.");
        } else {
            System.out.println("Error: El producto no se encuentra disponible en el inventario.");
        }
    }

    // Operación 2: Mostrar categoría de un producto
    public void mostrarCategoria(String producto) {
        if (inventarioGeneral.containsKey(producto)) {
            System.out.println("La categoría de '" + producto + "' es: " + inventarioGeneral.get(producto));
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    // Operación 3: Mostrar colección del usuario
    public void mostrarColeccionUsuario() {
        if (coleccionUsuario.isEmpty()) {
            System.out.println("Tu colección está vacía. Agrega productos primero.");
            return;
        }
        for (Map.Entry<String, Integer> entry : coleccionUsuario.entrySet()) {
            String producto = entry.getKey();
            String categoria = inventarioGeneral.get(producto);
            System.out.println("Categoría: " + categoria + " | Producto: " + producto + " | Cantidad: " + entry.getValue());
        }
    }

    // Operación 4: Mostrar colección del usuario ordenada por categoría
    public void mostrarColeccionOrdenada() {
        if (coleccionUsuario.isEmpty()) {
            System.out.println("Tu colección está vacía. Agrega productos primero.");
            return;
        }
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(coleccionUsuario.entrySet());
        lista.sort(Comparator.comparing(e -> inventarioGeneral.get(e.getKey())));
        for (Map.Entry<String, Integer> entry : lista) {
            System.out.println("Categoría: " + inventarioGeneral.get(entry.getKey()) + " | Producto: " + entry.getKey() + " | Cantidad: " + entry.getValue());
        }
    }

    // Operación 5: Mostrar todo el inventario
    public void mostrarInventarioCompleto() {
        for (Map.Entry<String, String> entry : inventarioGeneral.entrySet()) {
            System.out.println("Categoría: " + entry.getValue() + " | Producto: " + entry.getKey());
        }
    }

    // Operación 6: Mostrar inventario ordenado por categoría
    public void mostrarInventarioOrdenado() {
        List<Map.Entry<String, String>> lista = new ArrayList<>(inventarioGeneral.entrySet());
        lista.sort(Map.Entry.comparingByValue());

        for (Map.Entry<String, String> entry : lista) {
            System.out.println("Categoría: " + entry.getValue() + " | Producto: " + entry.getKey());
        }
    }
}