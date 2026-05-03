package observer;

public class PainelDigital implements Observer {

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Painel digital atualizou: " + mensagem);
    }
}