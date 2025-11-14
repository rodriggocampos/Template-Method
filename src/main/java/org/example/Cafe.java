package org.example;

public class Cafe extends BebidaQuente {

    @Override
    protected void adicionarIngredientePrincipal() {
        System.out.println("Adicionando pó de café...");
    }

    @Override
    protected void adicionarComplementos() {
        System.out.println("Adicionando açúcar e coando o café...");
    }

    @Override
    public String getTipo() {
        return "Café";
    }
}

