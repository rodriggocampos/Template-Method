package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ChaTest {
    @Test
    void deveRetornarTipoCha() {
        BebidaQuente bebida = new Cha();
        assertEquals("Chá", bebida.getTipo());
    }

    @Test
    void deveExecutarProcessoDePreparo() {
        BebidaQuente bebida = new Cha();
        assertEquals("Bebida pronta!", bebida.preparar());
    }

    @Test
    void deveRetornarInformacoes() {
        BebidaQuente bebida = new Cha();
        assertEquals("Chá - Processo concluído: Bebida pronta!", bebida.getInfo());
    }

}