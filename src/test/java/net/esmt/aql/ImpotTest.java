package net.esmt.aql;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ImpotTest {
    private ImpotService service;
    private static Instant debutTest;

    @BeforeAll
    static void avantTout() {
        debutTest = Instant.now();
        System.out.println("--- Debut des tests---");
    }

    @BeforeEach
    void intitalisation() {
        service = new ImpotService();
    }

    @ParameterizedTest
    @DisplayName("Scénarios de calcul d'impôt")
    @CsvSource({
            "100000, CELIBATAIRE, 0, 46666.66",
            "100000, CELIBATAIRE, 3, 23333.33",
            "200000, MARIE, 3, 40000.0",
            "1500000, MARIE, 8, 240000.0",
            "3100000, MARIE, 2, 0"
    })
    void testCalculNet(double brut, String situation, int enfants, double attendu) {

        assertEquals(attendu, service.calculerSalaireNet(brut, situation, enfants), 0.1);
    }

    @AfterEach
    void nettoyage() {
        service = null;
    }

    @AfterAll
    static void apresTout() {
        long duree = Duration.between(debutTest, Instant.now()).toMillis();
        System.out.println("--- Fin des tests ---");
        System.out.println("Temps de traitement total : " + duree + " ms");
    }
}
