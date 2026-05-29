package com.concours.gestionconcours.service;

import com.concours.gestionconcours.entity.Concours;
import com.concours.gestionconcours.repository.ConcoursRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConcoursService {

    private final ConcoursRepository concoursRepository;

    public ConcoursService(ConcoursRepository concoursRepository) {
        this.concoursRepository = concoursRepository;
    }

    public List<Concours> getAllConcours() { return concoursRepository.findAll(); }
    public Concours saveConcours(Concours concours) { return concoursRepository.save(concours); }
    public Concours getConcoursById(Long id) { return concoursRepository.findById(id).orElse(null); }
    public void deleteConcours(Long id) { concoursRepository.deleteById(id); }
    public List<Concours> searchConcours(String titre) { return concoursRepository.findByTitreContainingIgnoreCase(titre); }
}
