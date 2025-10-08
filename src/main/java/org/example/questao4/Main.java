package org.example.questao4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Pagamento credito = new CartaoCredito(2000.00);
        Pagamento boleto = new Boleto(1800.00);
        Integer formaPagamento;
        do {
            System.out.println("-------------------------");
            System.out.println("FORMA DE PAGAMENTO");
            System.out.println();
            System.out.println("1- Crédito");
            System.out.println("2- Boleto");
            System.out.println("-------------------------");
            formaPagamento = scan.nextInt();
            if (formaPagamento == 1) {
                credito.processarPagamento();
            } else if (formaPagamento == 2) {
                boleto.processarPagamento();
            }
        } while (formaPagamento > 2 || formaPagamento < 1);

    }
}
