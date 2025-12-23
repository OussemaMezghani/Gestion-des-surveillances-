package fseg.informatique.GestionSurveillances.config;

import fseg.informatique.GestionSurveillances.entity.Grade;
import fseg.informatique.GestionSurveillances.entity.Horaire;
import fseg.informatique.GestionSurveillances.entity.Matiere;
import fseg.informatique.GestionSurveillances.entity.Seance;
import fseg.informatique.GestionSurveillances.repository.GradeRepository;
import fseg.informatique.GestionSurveillances.repository.HoraireRepository;
import fseg.informatique.GestionSurveillances.repository.MatiereRepository;
import fseg.informatique.GestionSurveillances.repository.SeanceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            MatiereRepository matiereRepository,
            GradeRepository gradeRepository,
            HoraireRepository horaireRepository,
            SeanceRepository seanceRepository
    ) {
        return args -> {

            /* ================== MATIERES ================== */
            if (matiereRepository.count() == 0) {
                Matiere algo = new Matiere();
                algo.setNomMatiere("Algorithmique");
                algo.setNbPaquets(4);

                Matiere secu = new Matiere();
                secu.setNomMatiere("Sécurité");
                secu.setNbPaquets(3);

                Matiere jee = new Matiere();
                jee.setNomMatiere("JEE");
                jee.setNbPaquets(5);

                Matiere csharp = new Matiere();
                csharp.setNomMatiere("C#");
                csharp.setNbPaquets(4);

                Matiere php = new Matiere();
                php.setNomMatiere("PHP");
                php.setNbPaquets(3);

                matiereRepository.saveAll(List.of(algo, secu, jee, csharp, php));
            }

            /* ================== GRADES ================== */
            if (gradeRepository.count() == 0) {
                for (int i = 1; i <= 5; i++) {
                    Grade g = new Grade();
                    g.setGrade(i);                 // champ "grade" (1,2,3,…)
                    g.setChargeSurveillance(2);    // charge_surveillance = 2
                    gradeRepository.save(g);
                }
            }

            /* ================== HORAIRES ================== */
            if (horaireRepository.count() == 0) {

                Horaire h1 = new Horaire();
                h1.setHeureDebut(LocalTime.of(8, 30));
                h1.setHeureFin(LocalTime.of(10, 30));

                Horaire h2 = new Horaire();
                h2.setHeureDebut(LocalTime.of(11, 30));
                h2.setHeureFin(LocalTime.of(13, 30));

                Horaire h3 = new Horaire();
                h3.setHeureDebut(LocalTime.of(14, 30));
                h3.setHeureFin(LocalTime.of(16, 30));

                horaireRepository.saveAll(List.of(h1, h2, h3));
            }

            /* ================== SEANCES ================== */
            if (seanceRepository.count() == 0) {
                List<Horaire> horaires = horaireRepository.findAll();
                if (horaires.isEmpty()) {
                    System.out.println("⚠️ Aucun horaire trouvé, impossible de générer les séances");
                    return;
                }

                LocalDate start = LocalDate.of(2025, 12, 8);  // 08/12/2025
                LocalDate end   = LocalDate.of(2025, 12, 13); // 13/12/2025

                LocalDate date = start;
                while (!date.isAfter(end)) {
                    for (Horaire h : horaires) {
                        Seance s = new Seance();
                        s.setDateSeance(date);          // champ dateSeance ou setDate_seance selon ton entity
                        s.setHoraire(h);                // relation ManyToOne<Horaire>
                        s.setNbSurveillantsNecessaires(4);  // nb_surveillants_necessaires

                        seanceRepository.save(s);
                    }
                    date = date.plusDays(1);
                }
            }

            System.out.println("✅ Données de base initialisées (matières, grades, horaires, séances).");
        };
    }
}
