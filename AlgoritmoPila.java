// para invertir una frase como hola a todos, utilizaremos:
import java.util.Stack;

public class AlgoritmoPila {
    public static void main(String[] args) {
        String frase = "hola a todos";
        String fraseInvertida = invertirFrase(frase);
        System.out.println("Frase original: " + frase);
        System.out.println("Frase invertida: " + fraseInvertida);
    }

    public static String invertirFrase(String frase) {
        // se divide la frase en palabras usando split para separar por espacios

        String[] palabras = frase.split(" ");
        // aqui es donde se implementa la pila 
        Stack<String> pila = new Stack<>();
        // agregamos cada caracter de la frase a la pila (APILAR O PUSH)
        for (String palabra : palabras) {
            pila.push(palabra); 
        }
        // Se desapilan   (POP) los caracteres para construir la frase invertida
        StringBuilder resultado = new StringBuilder();
        while (!pila.isEmpty()) {
            resultado.append(pila.pop()).append(" ");
        }
        return resultado.toString();   
    }
}

