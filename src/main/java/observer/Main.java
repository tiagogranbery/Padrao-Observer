package observer;

public class Main {

    public static void main(String[] args) {

        Cardapio cardapio = new Cardapio();

        Observer cliente1 = new Cliente("João");
        Observer cliente2 = new Cliente("Maria");
        Observer painel = new PainelDigital();
        Observer delivery = new SistemaDelivery();

        cardapio.adicionarObserver(cliente1);
        cardapio.adicionarObserver(cliente2);
        cardapio.adicionarObserver(painel);
        cardapio.adicionarObserver(delivery);

        cardapio.adicionarItem("X-Bacon");
        cardapio.atualizarPreco("X-Bacon", 29.90);
    }
}