package org.example.graphql.services;

import org.example.graphql.dtos.EtudiantDTO;
import org.example.graphql.entities.Centre;
import org.example.graphql.entities.Etudiant;
import org.example.graphql.repositories.CentreRepository;
import org.example.graphql.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private CentreRepository centreRepository;

    // 🔹 Récupérer tous les étudiants
    public List<Etudiant> getStudents() {
        return etudiantRepository.findAll();
    }

    // 🔹 Récupérer un étudiant par son ID
    public Etudiant getEtudiant(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Étudiant avec id %d non trouvé", id)
                ));
    }

    // 🔹 Ajouter un nouvel étudiant
    public Etudiant addEtudiant(EtudiantDTO etudiantDTO) {
        Centre centre = centreRepository.findById(etudiantDTO.centreId())
                .orElseThrow(() -> new RuntimeException("Centre non trouvé"));

        Etudiant etudiant = Etudiant.builder()
                .nom(etudiantDTO.nom())
                .prenom(etudiantDTO.prenom())
                .genre(etudiantDTO.genre())
                .centre(centre)
                .build();

        return etudiantRepository.save(etudiant);
    }

    // 🔹 Mettre à jour un étudiant
    public Etudiant updateEtudiant(Long id, EtudiantDTO etudiantDTO) {
        return etudiantRepository.findById(id).map(existing -> {
            Centre centre = centreRepository.findById(etudiantDTO.centreId())
                    .orElseThrow(() -> new RuntimeException("Centre non trouvé"));

            existing.setNom(etudiantDTO.nom());
            existing.setPrenom(etudiantDTO.prenom());
            existing.setGenre(etudiantDTO.genre());
            existing.setCentre(centre);

            return etudiantRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException(
                String.format("Étudiant avec id %d non trouvé", id)
        ));
    }

    // 🔹 Supprimer un étudiant
    public String deleteEtudiant(Long id) {
        if (etudiantRepository.existsById(id)) {
            etudiantRepository.deleteById(id);
            return String.format("Étudiant %d supprimé avec succès", id);
        }
        return String.format("Étudiant %d non trouvé", id);
    }
}
