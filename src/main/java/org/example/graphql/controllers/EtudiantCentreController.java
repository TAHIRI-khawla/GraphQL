package org.example.graphql.controllers;

import org.example.graphql.dtos.EtudiantDTO;
import org.example.graphql.entities.Centre;
import org.example.graphql.entities.Etudiant;
import org.example.graphql.services.CentreService;
import org.example.graphql.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EtudiantCentreController {
    @Autowired
    EtudiantService etudiantService;

    @Autowired
    CentreService centreService;

    // 🔹 Récupérer tous les centres
    @QueryMapping
    public List<Centre> getAllCentres() {
        return centreService.centres();
    }

    // 🔹 Récupérer tous les étudiants
    @QueryMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getStudents();
    }

    // 🔹 Récupérer un centre par ID
    @QueryMapping
    public Centre getCentre(@Argument Long id) {
        return centreService.getCentre(id);
    }

    // 🔹 Récupérer un étudiant par ID
    @QueryMapping
    public Etudiant getEtudiant(@Argument Long id) {
        return etudiantService.getEtudiant(id);
    }

    // 🔹 Ajouter un étudiant
    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDTO etudiantDTO) {
        return etudiantService.addEtudiant(etudiantDTO);
    }

    // 🔹 Supprimer un étudiant
    @MutationMapping
    public String suppEtudiant(@Argument Long id) {
        return etudiantService.deleteEtudiant(id);
    }

    // 🔹 Mettre à jour un étudiant
    @MutationMapping
    public Etudiant updateEtudiant(@Argument Long id, @Argument EtudiantDTO etudiantDTO) {
        return etudiantService.updateEtudiant(id, etudiantDTO);
    }
}
