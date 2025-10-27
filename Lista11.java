import java.util.Scanner;

public class Lista11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int soma = 0;
        int numero;


        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número inteiro: ");
            numero = entrada.nextInt();
            soma += numero;
        }

        double media = soma / 5.0;

        System.out.println("A média aritmética dos números digitados é: " + media);

        entrada.close();
    }
}
