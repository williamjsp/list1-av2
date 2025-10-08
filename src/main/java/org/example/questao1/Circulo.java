package org.example.questao1;

public class Circulo extends Forma {

    public Circulo(String nome, Double raio) {
        super(nome, raio);
    }


    @Override
    public Double calcularArea() {
        final double PI = 3.14;
        return PI * (getRaio() * getRaio());
    }

    @Override
    public String toString() {
        return exibirNome() + " raio =" + getRaio();
    }
}
