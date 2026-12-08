package com.example.tutorato;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * VERSIONE 1 - "copre tutto": 100% righe e 100% branch...
 * ...ma PIT trova mutanti sopravvissuti. Perche'?
 */
class EsameTest {

    private final Esame esame = new Esame();

    @Test
    void votoAlto_superato() {
        assertTrue(esame.superato(30));
    }

    @Test
    void votoBasso_nonSuperato() {
        assertFalse(esame.superato(10));
    }

    @Test
    void votoNegativo_eccezione() {
        assertThrows(IllegalArgumentException.class, () -> esame.superato(-5));
    }

    @Test
    void votoOltre30_eccezione() {
        assertThrows(IllegalArgumentException.class, () -> esame.superato(31));
    }
}
