package fseg.informatique.GestionSurveillances;

import fseg.informatique.GestionSurveillances.entity.Enseignant;
import fseg.informatique.GestionSurveillances.entity.Matiere;
import fseg.informatique.GestionSurveillances.entity.Seance;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculsSurveillanceTest {

    @Test
    void testCalculChargeSurveillance() {
        Enseignant en1 = new Enseignant();

        int resultat = en1.calculerChargeSurveillance(16, 10);
        
        // (16 * 1.5) - 10 = 14
        assertEquals(14, resultat);
    }

    @Test
    void testCalculN() {
        Matiere m1 = new Matiere();
        m1.setNbPaquets(5);

        Matiere m2 = new Matiere();
        m2.setNbPaquets(10);

        Set<Matiere> matieres = new HashSet<>();
        matieres.add(m1);
        matieres.add(m2);

        Seance seance = new Seance();
        seance.setMatieres(matieres);

        int n = seance.calculerN(); // 5 + 10 = 15 → 15 * 1.5 = 22.5 → 22

        assertEquals(22, n);
    }
}
