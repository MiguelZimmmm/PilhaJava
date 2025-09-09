package Controller;
import java.util.Stack;

public class FatController {

    public long fatorial(int valor) {
        Stack<Integer> pilha = new Stack<>();
        
        // a. Empilhar de valor até 1
        for (int i = valor; i >= 1; i--) {
            pilha.push(i);
        }

        // b. Calcular fatorial desempilhando
        long resultado = 1;
        while (!pilha.isEmpty()) {
            resultado *= pilha.pop();
        }

        // c. Retornar o resultado
        return resultado;
    }
}

