package comandosrepeticao;

import java.util.Scanner;

public class Exerciciowhilemedia {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int i = 1;
        int soma = 0;

        while (i <= 5) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = entrada.nextInt();
            soma += numero;
            i++;
        }

        double media = soma / 5.0;
        System.out.println("A soma dos números é: " + soma);
        System.out.println("A média dos números é: " + media);
    }
}

