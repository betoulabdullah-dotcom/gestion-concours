package com.concours.gestionconcours.repository;

import com.concours.gestionconcours.entity.Resultat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResultatRepository extends JpaRepository<Resultat, Long> {
    List<Resultat> findByCandidatId(Long candidatId);
}
