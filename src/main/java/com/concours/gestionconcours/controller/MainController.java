package com.concours.gestionconcours.controller;

import com.concours.gestionconcours.entity.Candidat;
import com.concours.gestionconcours.repository.CandidatRepository;
import com.concours.gestionconcours.repository.ConcoursRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    private final CandidatRepository candidatRepository;
    private final ConcoursRepository concoursRepository;

    public MainController(CandidatRepository candidatRepository, ConcoursRepository concoursRepository) {
        this.candidatRepository = candidatRepository;
        this.concoursRepository = concoursRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("listConcours", concoursRepository.findAll());
        return "index";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("candidat", new Candidat());
        return "register";
    }

    @PostMapping("/register")
    public String saveCandidat(@ModelAttribute("candidat") Candidat candidat) {

        candidatRepository.save(candidat);
        return "redirect:/?success";
    }
}