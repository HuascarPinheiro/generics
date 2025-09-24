package br.com.hpinheiro.carros;

public class Suv extends Carro {
    public Suv(String modelo, int ano) {
        super(modelo, ano);
    }
    @Override
    public String categoria() {
        return "SUV";
    }
}