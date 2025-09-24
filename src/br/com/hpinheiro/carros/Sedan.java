package br.com.hpinheiro.carros;

public class Sedan extends Carro {
    public Sedan(String modelo, int ano) {
        super(modelo, ano);
    }
    @Override
    public String categoria() {
        return "Sedan";
    }
}