package comandosrepeticao;


import java.util.Scanner;

public class Exerciciofor2 {
    public static void main(String[] args) {

        double numero;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número:");
        numero = entrada.nextDouble();

        if(numero % 2 == 0){
            System.out.println("Esse número é PAR!");
        }else{
            System.out.println("Esse número é ÍMPAR!");
        }
    }
}
