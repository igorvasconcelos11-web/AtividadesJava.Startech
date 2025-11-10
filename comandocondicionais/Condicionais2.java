package comandocondicionais;

import java.util.Scanner;

public class Condicionais2 {
    public static void main(String[] args){

        int idade;
        Scanner entrada = new Scanner (System.in);


        System.out.println("Entre com a sua idadde");
        idade = entrada.nextInt();

        if (idade < 16){
            System.out.println("Você ainda não pode votar!");
        } else if (idade >18) {
            System.out.println("O Voto é opcional!");
        }else if((idade >=18) && (idade <= 69)){
            System.out.println("Voto obrigatório!");

        }else {
            System.out.println("voto opcional");
        }
    }

}
