package pacote_caneta;

public class ModeloCaneta {
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;


    void rabiscar() {


        if (this.tampada == true) {
            System.out.println("ERRO! A caneta está tampada!");
        } else {
            System.out.println("Estou rabiscando!");

        }
    }

    void tampar(){
        this.tampada = true;
    }

    void destampar(){
        this.tampada = false;

    }

    void desenhar() {

        if (this.tampada == true) {
            System.out.println("ERRO! A caneta está tampada!");
        } else {
            System.out.println("Estou desenhando!");

        }
    }

    void estado(){
        System.out.println("Esta caneta é do modelo: " + this.modelo);
        System.out.println("Esta caneta tem a cor: " + this.cor);
        System.out.println("Esta caneta tem ponta: " + this.ponta);
        System.out.println("Esta caneta esta com a carga em: " + this.carga +"%");
        System.out.println("Esta caneta esta tampada? " + this.tampada);
    }

}


