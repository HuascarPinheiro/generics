package br.com.hpinheiro.carros;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Lista de qualquer subtipo de Carro
        List<Carro> carros = new ArrayList<>();
        carros.add(new Sedan("Civic", 2022));
        carros.add(new Suv("Compass", 2024));
        carros.add(new Pickup("Hilux", 2021));

        System.out.println("Lista:");
        imprimir(carros);

  
        Garagem<Carro> garagem = new Garagem<>();
        garagem.adicionar(new Sedan("Corolla", 2023));
        garagem.adicionar(new Suv("Taos", 2022));
        garagem.adicionar(new Pickup("Ranger", 2020));

        System.out.println("\nGaragem:");
        imprimir(garagem.listar());

        List<Sedan> sedans = List.of(new Sedan("City", 2021), new Sedan("Jetta", 2020));
        System.out.println("\nSomente sedans:");
        imprimirSomenteLeitura(sedans);
    }

    private static void imprimir(List<Carro> lista) {
        for (Carro c : lista) System.out.println(c);
    }

    private static void imprimirSomenteLeitura(List<? extends Carro> lista) {
        for (Carro c : lista) System.out.println(c);
    }
}