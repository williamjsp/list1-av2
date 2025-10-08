package org.example.questao4;

public class Boleto extends Pagamento{

    public Boleto(Double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento de R$" + getValor() + " Realizado via boleto bancário");
    }
}
