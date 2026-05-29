package com.concours.gestionconcours.repository;

import com.concours.gestionconcours.entity.Concours;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConcoursRepository extends JpaRepository<Concours, Long> {
    List<Concours> findByTitreContainingIgnoreCase(String titre);
}
