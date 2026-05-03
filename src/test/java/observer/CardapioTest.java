package observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CardapioTest {

    @Test
    void deveNotificarObservers() {
        Cardapio cardapio = new Cardapio();

        Observer obs = mensagem -> assertTrue(mensagem.contains("X-Bacon"));

        cardapio.adicionarObserver(obs);
        cardapio.adicionarItem("X-Bacon");
    }
}