package observer;

public class SistemaDelivery implements Observer {

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Sistema delivery recebeu: " + mensagem);
    }
}