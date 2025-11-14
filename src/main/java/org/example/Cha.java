package org.example;
public class Cha extends BebidaQuente {

    @Override
    protected void adicionarIngredientePrincipal() {
        System.out.println("Adicionando saquinho de chá...");
    }

    @Override
    public String getTipo() {
        return "Chá";
    }
}
