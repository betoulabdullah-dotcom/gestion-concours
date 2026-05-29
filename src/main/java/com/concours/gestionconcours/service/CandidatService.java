package com.concours.gestionconcours.service;

import com.concours.gestionconcours.entity.Candidat;
import com.concours.gestionconcours.repository.CandidatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatService {

    private final CandidatRepository candidatRepository;

    public CandidatService(CandidatRepository candidatRepository) {
        this.candidatRepository = candidatRepository;
    }

    public List<Candidat> getAllCandidats() {
        return candidatRepository.findAll();
    }

    public void deleteCandidat(Long id) {
        candidatRepository.deleteById(id);
    }

    public List<Candidat> getCandidatsByStatut(String statut) {
        return candidatRepository.findByStatut(statut);
    }
}