package br.com.hpinheiro.carros;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Garagem<T extends Carro> {
    private final List<T> estoque = new ArrayList<>();

    public void adicionar(T carro) {
        estoque.add(carro);
    }

    public List<T> listar() {
        return Collections.unmodifiableList(estoque);
    }
}