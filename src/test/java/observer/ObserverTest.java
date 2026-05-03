package observer;

import org.junit.jupiter.api.Test;

public class ObserverTest {

    @Test
    void deveExecutarObserversSemErro() {
        Cardapio cardapio = new Cardapio();

        cardapio.adicionarObserver(new Cliente("Teste"));
        cardapio.adicionarObserver(new PainelDigital());

        cardapio.adicionarItem("X-Tudo");
    }
}