package comandocondicionais;


import java.util.Scanner;

public class Condicionais3 {
    public static void main(String[] args) {


        int mes = 7;
        String name_mes;

        switch (mes) {
            case 1:
                name_mes = "Janeiro";
                break;
            case 2:
                name_mes = "Fevereiro";
                break;
            case 3:
                name_mes = "Março";
                break;
            case 4:
                name_mes = "Abril";
                break;
            case 5:
                name_mes = "Maio";
                break;
            case 6:
                name_mes = "Junho";
                break;
            case 7:
                name_mes = "Julho";
                break;
            case 8:
                name_mes = "Agosto";
                break;
            case 9:
                name_mes = "Setembro";
                break;
            case 10:
                name_mes = "Outubro";
                break;
            case 11:
                name_mes = "Novembro";
                break;
            case 12:
                name_mes = "Dezembro";
                break;
            default:
                name_mes = "Mês inválido";
                System.out.println("O mês escolhido foi: " + name_mes);
        }
    }
}
