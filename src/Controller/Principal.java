package Controller;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        // 1. Solicita número entre 0 e 10
        do {
            System.out.print("Digite um número inteiro entre 0 e 10: ");
            numero = scanner.nextInt();
        } while (numero < 0 || numero > 10);

        // 2. Chama o método fatorial
        FatController controller = new FatController();
        long resultado = controller.fatorial(numero);

        // 3. Exibe o resultado
        System.out.println("Fatorial de " + numero + " é: " + resultado);

        scanner.close();
    }
}

