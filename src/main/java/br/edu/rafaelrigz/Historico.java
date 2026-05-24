package br.edu.rafaelrigz;

import java.util.ArrayList;
import java.util.List;

public class Historico {

    // Atributo privado — lista que armazena os registros de cálculos
    private List<String> registros = new ArrayList<>();

    // Adiciona um novo registro ao histórico
    public void adicionar(String r) {
        registros.add(r);
    }

    // Exibe todos os registros do histórico
    public void exibir() {
        if (registros.isEmpty()) {
            System.out.println("Nenhum cálculo registrado.");
            return;
        }
        System.out.println("\n===== HISTÓRICO DE CÁLCULOS =====");
        for (String r : registros) {
            System.out.println("  → " + r);
        }
        System.out.println("=================================");
    }
}