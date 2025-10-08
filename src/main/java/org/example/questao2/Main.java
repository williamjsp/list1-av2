package org.example.questao2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Funcionario gerente1 = new Gerente("William");

        Funcionario gerente2 = new Gerente("Letícia");

        Funcionario vendedor1 = new Vendedor("Pedro");

        Funcionario vendedor2 = new Vendedor("Paulo");

        List<Funcionario> listaFuncionarios = new ArrayList<>();

        listaFuncionarios.add(gerente1);
        listaFuncionarios.add(gerente2);
        listaFuncionarios.add(vendedor1);
        listaFuncionarios.add(vendedor2);

        for(Funcionario funcionario : listaFuncionarios){
            funcionario.exibirDados();
        }
    }
}
