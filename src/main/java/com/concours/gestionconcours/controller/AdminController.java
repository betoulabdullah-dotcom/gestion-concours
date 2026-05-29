package com.concours.gestionconcours.controller;

import com.concours.gestionconcours.entity.Candidat;
import com.concours.gestionconcours.entity.Concours;
import com.concours.gestionconcours.repository.CandidatRepository;
import com.concours.gestionconcours.repository.ConcoursRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AdminController {

    private final ConcoursRepository concoursRepository;
    private final CandidatRepository candidatRepository;

    public AdminController(ConcoursRepository concoursRepository, CandidatRepository candidatRepository) {
        this.concoursRepository = concoursRepository;
        this.candidatRepository = candidatRepository;
    }

    @GetMapping("/admin/dashboard")
    public String showDashboard(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        model.addAttribute("listConcours", concoursRepository.findAll());

        if (keyword != null && !keyword.trim().isEmpty()) {
            model.addAttribute("listCandidats", candidatRepository.findByNomCompletContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("listCandidats", candidatRepository.findAll());
        }

        model.addAttribute("totalConcours", concoursRepository.count());
        model.addAttribute("totalCandidats", candidatRepository.count());

        return "admin_dashboard";
    }

    @GetMapping("/admin/concours/new")
    public String showCreateForm(Model model) {
        model.addAttribute("concours", new Concours());
        return "concours_form";
    }

    @PostMapping("/admin/concours/save")
    public String saveConcours(@ModelAttribute("concours") Concours concours) {
        concoursRepository.save(concours);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/concours/delete/{id}")
    public String deleteConcours(@PathVariable("id") Long id) {
        concoursRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/concours/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Concours concours = concoursRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id invalide:" + id));
        model.addAttribute("concours", concours);
        return "edit_concours";
    }

    @PostMapping("/admin/concours/update/{id}")
    public String updateConcours(@PathVariable("id") Long id, @ModelAttribute("concours") Concours concours) {
        concours.setId(id);
        concoursRepository.save(concours);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/candidat/accepter/{id}")
    public String accepterCandidat(@PathVariable("id") Long id) {
        Candidat candidat = candidatRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id invalide:" + id));
        candidat.setStatut("VALIDE");
        candidatRepository.save(candidat);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/candidat/refuser/{id}")
    public String refuserCandidat(@PathVariable("id") Long id) {
        Candidat candidat = candidatRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id invalide:" + id));
        candidat.setStatut("REJETE");
        candidatRepository.save(candidat);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/candidat/note/{id}")
    public String attribuerNote(@PathVariable("id") Long id, @RequestParam("note") Double note) {
        Candidat candidat = candidatRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id invalide:" + id));


        if(note >= 10.0) {
            candidat.setStatut("ADMIS");
        } else {
            candidat.setStatut("A JOURNE");
        }
        candidatRepository.save(candidat);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/candidat/delete/{id}")
    public String deleteCandidat(@PathVariable("id") Long id) {
        candidatRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}