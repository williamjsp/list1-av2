package org.example.questao2;

import java.math.BigDecimal;

public class Gerente extends Funcionario{
    public Gerente(String name) {
        super(name);
    }

    @Override
    public Double calcularsalario() {
        Double salarioGerente = getSalarioBase().add(
                getSalarioBase().multiply(BigDecimal.valueOf(0.20))).doubleValue();

        setSalarioBase(BigDecimal.valueOf(salarioGerente));
        return salarioGerente;
    }
}
