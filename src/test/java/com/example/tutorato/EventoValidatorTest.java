package com.example.tutorato;

import com.example.tutorato.EventoValidator.Esito;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Category Partition -> test frame -> test parametrizzato (un frame = una riga). */
class EventoValidatorTest {

    // L'ambiente e' fissato: "adesso" e' sempre il 10/12/2026 alle 12:00
    private static final Clock CLOCK = Clock.fixed(
            Instant.parse("2026-12-10T12:00:00Z"), ZoneOffset.UTC);
    private static final LocalDateTime ADESSO = LocalDateTime.now(CLOCK);

    private final EventoValidator validator = new EventoValidator(CLOCK);

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        // frame        , lunghezza nome, minuti da adesso, lunghezza descr., esito atteso
        "TC_1a LN1 vuoto ,  0 ,  60 ,  10 , NOME_NON_VALIDO",
        "TC_1b LN1 31 car, 31 ,  60 ,  10 , NOME_NON_VALIDO",
        "TC_2  LN2 CD1   , 10 ,   0 ,  10 , DATA_NEL_PASSATO",      // bordo: proprio adesso
        "TC_3  CD2 LD1   , 10 ,  60 , 256 , DESCRIZIONE_TROPPO_LUNGA",
        "TC_4  tutto OK  , 30 ,   1 , 255 , OK"                     // bordi validi
    })
    void organizzaEvento(String frame, int lungNome, int minuti, int lungDescr, Esito atteso) {
        Esito esito = validator.valida("x".repeat(lungNome),
                                       ADESSO.plusMinutes(minuti),
                                       "d".repeat(lungDescr));
        assertEquals(atteso, esito);
    }
}
