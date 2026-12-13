package br.udesc.ceavi.rangoja.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class CatalogoRestaurantes {
    private final List<Restaurante> restaurantes = new ArrayList<>();

    public void cadastrar(Restaurante restaurante) {
        Objects.requireNonNull(restaurante);
        boolean nomeJaCadastrado = restaurantes.stream()
                .anyMatch(cadastrado -> cadastrado.getNome().equalsIgnoreCase(restaurante.getNome()));
        if (nomeJaCadastrado) {
            throw new IllegalArgumentException("Já existe um restaurante com esse nome.");
        }
        restaurantes.add(restaurante);
    }

    public List<Restaurante> listarTodos() {
        return Collections.unmodifiableList(restaurantes);
    }
}
