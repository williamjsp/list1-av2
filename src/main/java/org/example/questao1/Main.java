package org.example.questao1;

public class Main {
    public static void main(String[] args) {
        Forma circulo = new Circulo("bola", 15.00);

        System.out.println("Área do Círculo: " + circulo.calcularArea());
        System.out.println(circulo.exibirNome());
    }
}