package pacote_caneta;

public class Caneta {

    public static void main(String[] args){
        ModeloCaneta caneta1 = new ModeloCaneta();

        caneta1.modelo = "Bic Crystal";
        caneta1.cor = "Azul";
        caneta1.ponta = 0.5f;
        caneta1.carga = 80;
        caneta1.tampada = false;

        caneta1.estado();
        caneta1.destampar();
        caneta1.desenhar();
    }

}
