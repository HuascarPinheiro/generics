package br.com.hpinheiro.carros;

public class Pickup extends Carro {
    public Pickup(String modelo, int ano) {
        super(modelo, ano);
    }
    @Override
    public String categoria() {
        return "Pickup";
    }
}

