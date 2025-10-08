package org.example.questao2;

import java.math.BigDecimal;

public abstract class Funcionario {
    private String name;
    private BigDecimal salarioBase = BigDecimal.valueOf(1000.00);

    public Funcionario(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(BigDecimal salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void exibirDados(){
        System.out.println("---------------\n" + "Funcionário: " + name +
                "\n Salário: " + calcularsalario() + "\n---------------" );
    }
    public abstract Double calcularsalario();

}
