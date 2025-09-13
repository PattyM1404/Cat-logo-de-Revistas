package catalogo;

import java.util.ArrayList;
import java.util.List;

/**
 * Catalog - clase que administra un catálogo de títulos de revistas.
 * Contiene métodos para agregar títulos, mostrar el catálogo y buscar
 * de forma recursiva un título (búsqueda lineal recursiva).
 */
public class Catalog {
    // Lista interna que almacena los títulos de revistas
    private List<String> titulos;

    /**
     * Constructor: inicializa la lista y carga al menos 10 títulos
     * para cumplir el requisito "Ingresar al menos 10 títulos".
     */
    public Catalog() {
        this.titulos = new ArrayList<>();
        cargarTitulosIniciales();
    }

    /**
     * Agrega un título al catálogo. Se hace trim para evitar espacios
     * en los extremos.
     * @param titulo título de la revista a agregar
     */
    public void agregarTitulo(String titulo) {
        if (titulo == null) return;
        String t = titulo.trim();
        if (!t.isEmpty()) {
            titulos.add(t);
        }
    }

    /**
     * Devuelve la lista de títulos (lectura).
     * @return lista de títulos
     */
    public List<String> getTitulos() {
        return titulos;
    }

    /**
     * Método público que inicia la búsqueda recursiva.
     * @param titulo título a buscar
     * @return true si el título se encuentra, false si no
     */
    public boolean buscarRecursivo(String titulo) {
        if (titulo == null) return false;
        return buscarRecursivoAux(titulo.trim(), 0);
    }

    /**
     * Búsqueda recursiva auxiliar (lineal).
     * Compara cada elemento con equalsIgnoreCase para hacer la búsqueda
     * sin distinguir mayúsculas/minúsculas.
     *
     * @param titulo título buscado (ya trim)
     * @param indice índice actual en la lista
     * @return true si se encontró; false si se llegó al final sin encontrarlo
     */
    private boolean buscarRecursivoAux(String titulo, int indice) {
        // caso base: índice fuera de rango -> no encontrado
        if (indice >= titulos.size()) {
            return false;
        }
        // comparación ignorando mayúsculas
        if (titulos.get(indice).equalsIgnoreCase(titulo)) {
            return true; // encontrado
        }
        // llamada recursiva al siguiente índice
        return buscarRecursivoAux(titulo, indice + 1);
    }

    /**
     * Método iterativo equivalente (opcional): búsqueda lineal iterativa.
     * Lo dejo por si prefieres comparar enfoques.
     * @param titulo título a buscar
     * @return true si existe, false si no
     */
    public boolean buscarIterativo(String titulo) {
        if (titulo == null) return false;
        String t = titulo.trim();
        for (String s : titulos) {
            if (s.equalsIgnoreCase(t)) return true;
        }
        return false;
    }

    /**
     * Muestra todos los títulos del catálogo por consola, numerados.
     */
    public void mostrarTitulos() {
        if (titulos.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        System.out.println("Catálogo de revistas:");
        for (int i = 0; i < titulos.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, titulos.get(i));
        }
    }

    /**
     * Carga 10 títulos iniciales de ejemplo. Modifica estos títulos
     * si quieres otros nombres.
     */
    private void cargarTitulosIniciales() {
        agregarTitulo("Revista Tecnología");
        agregarTitulo("Ciencia Hoy");
        agregarTitulo("Economía Global");
        agregarTitulo("Salud y Vida");
        agregarTitulo("Moda Actual");
        agregarTitulo("Viajes y Turismo");
        agregarTitulo("Arte y Cultura");
        agregarTitulo("Deportes Plus");
        agregarTitulo("Negocios Hoy");
        agregarTitulo("Hogar y Estilo");
    }
}
