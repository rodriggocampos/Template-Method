package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CafeTest {
    @Test
    void deveRetornarTipoCafe() {
        BebidaQuente bebida = new Cafe();
        assertEquals("Café", bebida.getTipo());
    }

    @Test
    void deveExecutarProcessoDePreparo() {
        BebidaQuente bebida = new Cafe();
        assertEquals("Bebida pronta!", bebida.preparar());
    }

    @Test
    void deveRetornarInformacoes() {
        BebidaQuente bebida = new Cafe();
        assertEquals("Café - Processo concluído: Bebida pronta!", bebida.getInfo());
    }
}