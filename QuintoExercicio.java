import java.util.Scanner;



public class QuintoExercicio {
    public static void main(String args[]) {
        ;

        float nota1;
        float nota2;
        float nota3;
        float nota4;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite sua nota");
        nota1 = entrada.nextFloat();

        System.out.println("Digite sua nota");
        nota2 = entrada.nextFloat();

        System.out.println("Digite sua nota");
        nota3 = entrada.nextFloat();

        System.out.println("Digite sua nota");
        nota4 = entrada.nextFloat();


        float media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("Sua média é:" + media);

        if (media >= 6){

            System.out.println("Parabéns, você foi aprovado");

    }else if(media>=5){
            System.out.println("você está de recuperação");
        }else{
            System.out.println("você está reprovado!");

        }
    }
}

