package org.example.questao1;

public abstract class Forma {
    private String nome;
    private Double raio;

    public Forma(String nome, Double raio) {
        this.nome = nome;
        this.raio = raio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getRaio() {
        return raio;
    }

    public void setRaio(Double raio) {
        this.raio = raio;
    }

    public abstract Double calcularArea();

    public String exibirNome(){
        return nome;
    }
}
