package comandosrepeticao;

import java.util.Scanner;

public class ParouImparWhile {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int i = 1;

        while (i <= 10) {
            System.out.print("Digite um número: ");
            int numero = entrada.nextInt();

            if (numero % 2 == 0) {
                System.out.println("Esse número é PAR!");
            } else {
                System.out.println("Esse número é ÍMPAR!");
            }
        }

    }
}



