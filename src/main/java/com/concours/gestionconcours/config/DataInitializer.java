package com.concours.gestionconcours.config;

import com.concours.gestionconcours.entity.Concours;
import com.concours.gestionconcours.repository.ConcoursRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ConcoursRepository concoursRepository;

    public DataInitializer(ConcoursRepository concoursRepository) {
        this.concoursRepository = concoursRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (concoursRepository.count() == 0) {

            Concours miage = new Concours();
            miage.setTitre("Concours LICENCE MIAGE - Mauritanie");
            miage.setDescription("Concours d'accès à la Licence Méthodes Informatiques Appliquées à la Gestion des Entreprises.");
            miage.setDateConcours(LocalDate.of(2026, 10, 1));
            concoursRepository.save(miage);


            Concours daii = new Concours();
            daii.setTitre("Concours Licence DAII - Mauritanie");
            daii.setDescription("Concours d'accès à la Licence en Développement d'Applications et Informatique Industrielle.");
            daii.setDateConcours(LocalDate.of(2026, 9, 18));
            concoursRepository.save(daii);


            Concours bac = new Concours();
            bac.setTitre("Baccalauréat National Mauritanien");
            bac.setDescription("Examen national officiel du Baccalauréat pour les séries Scientifiques (D) et Mathématiques (C).");
            bac.setDateConcours(LocalDate.of(2026, 6, 22));
            concoursRepository.save(bac);
        }
    }
}