package com.concours.gestionconcours.repository;

import com.concours.gestionconcours.entity.Epreuve;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EpreuveRepository extends JpaRepository<Epreuve, Long> {
}
