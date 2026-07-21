//algoritmo implementando  una cola en Java para simular lista de espera en supermecado agregando clientes a la cola en tiempo de ejecucion
//linkedlist para lista enlazada
//interfaz queue implementar la cola FIFO (First In First Out) para simular la lista de espera en un supermercado

import java.util.LinkedList;
import java.util.Queue;

public class AlgoritmoCola {
    public static void main(String[] args) {
        
        // 1. Creamos la cola (Queue) 
        Queue<String> cola = new LinkedList<>();

        // 2. ENCOLAR es decir, Llegan los clientes a la fila 
        System.out.println("--- LLEGAN CLIENTES ---");
        cola.add("Cliente 1");
        System.out.println("Llegó: Cliente 1");
        
        cola.add("Cliente 2");
        System.out.println("Llegó: Cliente 2");
        
        cola.add("Cliente 3");
        System.out.println("Llegó: Cliente 3");

        // 3. MOSTRAR para ver  quiénes están esperando
        System.out.println("\nClientes en espera: " + cola);

        // 4. DESENCOLAR y  Atendemos al primero que llegó (FIFO: Primero en entrar, primero en salir)
        System.out.println("\n--- ATENDIENDO ---");
        
        // poll() atiende y SACA de la fila al "Cliente 1"
        String atendido = cola.poll(); 
        System.out.println("Se atendió a: " + atendido);

        // 5. MOSTRAR: Vemos cómo quedó la fila después de atender a uno
        System.out.println("\nClientes restantes en la fila: " + cola);
    }
}