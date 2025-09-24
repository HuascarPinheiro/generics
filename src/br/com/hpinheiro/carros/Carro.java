package br.com.hpinheiro.carros;

public abstract class Carro {
    private final String modelo;
    private final int ano;

    protected Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getModelo() { return modelo; }
    public int getAno() { return ano; }

    public abstract String categoria();

    @Override
    public String toString() {
        return getModelo() + " " + getAno() + " (" + categoria() + ")";
    }
}