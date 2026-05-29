package com.concours.gestionconcours.repository;

import com.concours.gestionconcours.entity.Candidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CandidatRepository extends JpaRepository<Candidat, Long> {

    List<Candidat> findByStatut(String statut);

    List<Candidat> findByNomCompletContainingIgnoreCaseOrEmailContainingIgnoreCase(String nomComplet, String email);
}