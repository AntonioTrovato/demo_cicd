package com.example.tutorato;

import java.time.Clock;
import java.time.LocalDateTime;

/**
 * Validazione di "Organizza evento" (RF_GCL_5, esempio Category Partition).
 * Controlli nell'ordine dello use case: nome, data/ora, descrizione.
 */
public class EventoValidator {

    public enum Esito { OK, NOME_NON_VALIDO, DATA_NEL_PASSATO, DESCRIZIONE_TROPPO_LUNGA }

    private final Clock clock;   // l'ambiente (l'ora corrente) e' iniettato: il test lo controlla

    public EventoValidator(Clock clock) {
        this.clock = clock;
    }

    public Esito valida(String nome, LocalDateTime dataOra, String descrizione) {
        if (nome == null || nome.length() < 1 || nome.length() > 30) {
            return Esito.NOME_NON_VALIDO;                       // LN1
        }
        if (dataOra == null || !dataOra.isAfter(LocalDateTime.now(clock))) {
            return Esito.DATA_NEL_PASSATO;                      // CD1
        }
        if (descrizione != null && descrizione.length() > 255) {
            return Esito.DESCRIZIONE_TROPPO_LUNGA;              // LD1
        }
        return Esito.OK;                                        // LN2, CD2, LD2
    }
}
