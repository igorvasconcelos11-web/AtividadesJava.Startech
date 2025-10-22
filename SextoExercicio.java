import java.util.Scanner;

    public class SextoExercicio {
    public static void main(String args[]) {
        Scanner input = new
        Scanner(System.in);

        System.out.println("Digite o primeiro numero inteiro");
        int numero1 = input.nextInt();
        System.out.println("Digite o segundo numero inteiro" );
        int numero2 = input.nextInt();

        int soma = numero1 + numero2;
        int subtracao = numero1 - numero2;
        int multiplicacao = numero1 * numero2;
        int divisao = numero1 / numero2;

        System.out.println("A soma é:" + soma );
        System.out.println("A subtração é:" + subtracao );
        System.out.println("A multiplicação é:" + multiplicacao );
        System.out.println("A divisão é:" + divisao);



        }
    }

