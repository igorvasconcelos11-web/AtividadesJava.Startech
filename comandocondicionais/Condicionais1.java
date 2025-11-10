package comandocondicionais;
import java.util.*;
public class Condicionais1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero1;
        int numero2;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Entre com o primeiro número");
        numero1= entrada.nextInt();

        System.out.println("Entre com o segundo número");
        numero2= entrada.nextInt();

        if(numero1 > numero2){
            System.out.println("O número maior é: " + numero1);
        }else if(numero2 > numero1 ){
            System.out.println("O número maior é " + numero2);
        }else{
            System.out.println("Os números são iguais");
        }


    }

}
