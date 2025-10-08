package org.example.questao4;

public class CartaoCredito extends Pagamento{

    public CartaoCredito(Double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento de R$" + getValor() + " Realizado com cartão de crédito");
    }
}
