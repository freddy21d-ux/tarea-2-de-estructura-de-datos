//  calculo de el factorial de 5 utilizando recursividad

public class funcionRecursiva {

    // Método recursivo para calcular el factorial
    public static int factorial(int n) {

        // El factorial de 0 es 1 (0! = 1) entonces Cuando n llega a 0, la función deja de llamarse a sí misma
        if (n == 0) {
            return 1;
        } 
        // Se multiplica el valor actual de 'n' por el resultado de factorial(n - 1)
        else {
            // aqui es donde se implementa la recursividad
            return n * factorial(n - 1); 
        }
    }

    public static void main(String[] args) {
        int numero = 5;
        
        // Llamada inicial al método recursivo
        int resultado = factorial(numero);
        
        // Imprime el resultado final: 120
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }
}