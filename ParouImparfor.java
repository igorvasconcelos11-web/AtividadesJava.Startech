package comandosrepeticao;

import java.util.Scanner;

public class ParouImparfor {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        for (int i = 0; i <= 10; i++) {
            System.out.print("Digite um número: ");
            int numero = entrada.nextInt();

            if (numero % 2 == 0) {
                System.out.println("Esse número é PAR!");
            } else {
                System.out.println("Esse número é ÍMPAR!");
            }
            System.out.println(); // linha em branco para separar as iterações
        }

        entrada.close();
    }
}
