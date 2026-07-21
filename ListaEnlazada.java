import java.util.LinkedList;

public class ListaEnlazada {
    // Declaramos la lista enlazada 
    private LinkedList<String> lista = new LinkedList<>();

    // Método para agregar una tarea al final de la lista enlazada
    public void agregarElemento(String elemento) {
        lista.add(elemento); 
        System.out.println("\"" + elemento + "\" ha sido agregada a la lista.");
    }

    // Método para eliminar una tarea
    public void eliminarElemento(String elemento) {
        // .remove(elemento) busca el texto en la lista enlazada, lo elimina si existe y retorna true
        if (lista.remove(elemento)) {
            System.out.println("\"" + elemento + "\" ha sido completada/eliminada.");
        } else {
            System.out.println("La tarea \"" + elemento + "\" no se encuentra en la lista.");
        }
    }

    // Método para mostrar todas las tareas pendientes
    public void mostrarLista() {
        if (!lista.isEmpty()) { 
            System.out.println("\n--- TAREAS PENDIENTES ---");
            // Imprimimos la lista 
            System.out.println(lista);
        } else {
            System.out.println("La lista de tareas está vacía.");
        }
    }

    // Método donde simulamos el uso del listado de tareas
    public static void main(String[] args) {
        // Instanciamos la clase ListaEnlazada
        ListaEnlazada misTareas = new ListaEnlazada();

        System.out.println("=== MI LISTADO DE TAREAS ===");

        //  se agregan tareas
        misTareas.agregarElemento("Estudiar Estructura de Datos");
        misTareas.agregarElemento("Comprar despensa");
        misTareas.agregarElemento("Hacer ejercicio");

        // se muestra la lista actual
        misTareas.mostrarLista();

        // 3. Eliminamos una tarea
        System.out.println("\n--- ACTUALIZANDO TAREAS ---");
        misTareas.eliminarElemento("Comprar despensa");

        // 4. Mostramos nuevamente para ver cómo quedó la lista enlazada
        misTareas.mostrarLista();
    }
}