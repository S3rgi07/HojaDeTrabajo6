package hoja6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seleccione la implementación de Map a utilizar:"); // [cite: 19]
        System.out.println("1. HashMap"); // [cite: 20]
        System.out.println("2. TreeMap"); // [cite: 21]
        System.out.println("3. LinkedHashMap"); // [cite: 22]
        int tipoMapa = scanner.nextInt();
        scanner.nextLine();

        ControladorTienda tienda = new ControladorTienda(tipoMapa);
        tienda.cargarInventario("ListadoProducto.txt");

        int opcion = 0;
        while (opcion != 7) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Agregar un producto a la colección"); // [cite: 31]
            System.out.println("2. Mostrar la categoría de un producto"); // [cite: 34]
            System.out.println("3. Mostrar datos de la colección"); // [cite: 35]
            System.out.println("4. Mostrar colección ordenada por categoría"); // [cite: 36]
            System.out.println("5. Mostrar todo el inventario"); // [cite: 37]
            System.out.println("6. Mostrar inventario ordenado por categoría"); // [cite: 38]
            System.out.println("7. Salir");
            System.out.print("Ingrese una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del producto a agregar: ");
                    tienda.agregarProductoUsuario(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Ingrese el nombre del producto: ");
                    tienda.mostrarCategoria(scanner.nextLine());
                    break;
                case 3:
                    tienda.mostrarColeccionUsuario();
                    break;
                case 4:
                    tienda.mostrarColeccionOrdenada();
                    break;
                case 5:
                    tienda.mostrarInventarioCompleto();
                    break;
                case 6:
                    tienda.mostrarInventarioOrdenado();
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        scanner.close();
    }
}