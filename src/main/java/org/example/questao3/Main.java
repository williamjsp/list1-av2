package org.example.questao3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Animal cachorro = new Cachorro();
        Animal gato = new Gato();
        Animal passaro = new Passaro();

        ArrayList<Animal> listaAnimais = new ArrayList<>();

        listaAnimais.add(cachorro);
        listaAnimais.add(gato);
        listaAnimais.add(passaro);

        for(Animal animal : listaAnimais){
            animal.emitirSom();
        }
    }
}
