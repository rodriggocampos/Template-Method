package org.example;

public abstract class BebidaQuente {

    public final String preparar() {
        ferverAgua();
        adicionarIngredientePrincipal();
        adicionarComplementos();
        return "Bebida pronta!";
    }

    private void ferverAgua() {
        System.out.println("Fervendo água...");
    }

    protected abstract void adicionarIngredientePrincipal();

    protected void adicionarComplementos() {
        System.out.println("Sem complementos.");
    }

    public String getTipo() {
        return "BebidaQuente";
    }

    public String getInfo() {
        return getTipo() + " - Processo concluído: " + preparar();
    }
}

