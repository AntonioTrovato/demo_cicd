package com.example.tutorato;

/**
 * SPECIFICA (contratto):
 *  - input: voto intero in [0, 30]
 *  - output: true se l'esame e' superato (voto >= 18), false altrimenti
 *  - voto fuori da [0, 30]: IllegalArgumentException
 */
public class Esame {

    public boolean superato(int voto) {
        if (voto < 0 || voto > 30) {
            throw new IllegalArgumentException("Voto fuori range: " + voto);
        }
        return voto >= 18;
    }
}
