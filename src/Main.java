package catalogo;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main - clase con el método main que ejecuta un menú interactivo.
 * Permite al usuario:
 *  1) Agregar un título
 *  2) Buscar un título (usa la búsqueda recursiva)
 *  3) Mostrar todos los títulos
 *  4) Salir
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Catalog catalog = new Catalog(); // instanciamos el catálogo (ya trae 10 títulos)
        System.out.println("=== Catálogo de Revistas (Java - NetBeans) ===");

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            System.out.print("Elige una opción: ");
            String linea = sc.nextLine();
            int opcion;
            try {
                opcion = Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Ingresa un número del 1 al 4.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el título de la revista a agregar: ");
                    String nuevo = sc.nextLine();
                    if (nuevo == null || nuevo.trim().isEmpty()) {
                        System.out.println("Título vacío. No se agregó.");
                    } else {
                        catalog.agregarTitulo(nuevo);
                        System.out.println("Título agregado correctamente.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el título a buscar: ");
                    String buscar = sc.nextLine();
                    if (buscar == null || buscar.trim().isEmpty()) {
                        System.out.println("Entrada vacía. Intenta de nuevo.");
                    } else {
                        // usamos la búsqueda recursiva según el enunciado
                        boolean encontrado = catalog.buscarRecursivo(buscar);
                        if (encontrado) {
                            System.out.println("Encontrado");
                        } else {
                            System.out.println("No encontrado");
                        }
                    }
                    break;

                case 3:
                    catalog.mostrarTitulos();
                    break;

                case 4:
                    System.out.println("Saliendo. ¡Hasta luego!");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida. Selecciona 1, 2, 3 o 4.");
            }
            System.out.println(); // línea en blanco para separar iteraciones
        }

        sc.close();
    }

    /**
     * Muestra el menú de opciones al usuario.
     */
    private static void mostrarMenu() {
        System.out.println("Menu:");
        System.out.println(" 1) Agregar título");
        System.out.println(" 2) Buscar título (búsqueda recursiva)");
        System.out.println(" 3) Mostrar catálogo");
        System.out.println(" 4) Salir");
    }
}
