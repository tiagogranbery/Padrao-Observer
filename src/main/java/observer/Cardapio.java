package observer;

import java.util.ArrayList;
import java.util.List;

public class Cardapio implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private String ultimaAtualizacao;

    @Override
    public void adicionarObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers() {
        for (Observer observer : observers) {
            observer.atualizar(ultimaAtualizacao);
        }
    }

    public void adicionarItem(String item) {
        this.ultimaAtualizacao = "Novo item adicionado: " + item;
        notificarObservers();
    }

    public void atualizarPreco(String item, double preco) {
        this.ultimaAtualizacao = "Preço atualizado: " + item + " = R$ " + preco;
        notificarObservers();
    }
}