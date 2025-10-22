import java.util.Scanner;


public class QuartoExercicio {
    public static void main(String args[]) {
        ;

        float peso;
        float altura;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu peso");
        peso = entrada.nextFloat();

        System.out.println("Digite sua altura");
        altura = entrada.nextFloat();

        float imc = peso / (altura * altura);

        System.out.println("Seu IMC é:" + imc);

        if (imc >= 18.5) {
            System.out.println("Você está abaixo do peso");
        } else if (imc >= 18.6 && imc <= 24.9) {
            System.out.println("Peso ideal(Parabéns!)");
        } else if (imc >= 25.0 && imc >=29.9 ){
            System.out.println("Levemente acima do peso");
        } else if (imc >= 29.9 && imc >=40.6 ){
            System.out.println("você está acima do peso");
        }


    }
}
