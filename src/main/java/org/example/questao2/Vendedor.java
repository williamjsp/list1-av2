package org.example.questao2;

import java.math.BigDecimal;

public class Vendedor extends Funcionario {

    public Vendedor(String name) {
        super(name);
    }
    @Override
    public Double calcularsalario() {
        Double salarioVendedor = getSalarioBase().add(
                getSalarioBase().multiply(BigDecimal.valueOf(0.10))).doubleValue();

        setSalarioBase(BigDecimal.valueOf(salarioVendedor));

        return salarioVendedor;
    }
}
