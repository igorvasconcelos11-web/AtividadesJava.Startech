package comandosrepeticao;

public class ExemploDoWhile {
    public static void main(String[] args) {
        int i = 0; // inicialização

        do {
            System.out.println(i);
            i+=2;
        } while (i <= 200); // condição testada no final
    }
}
