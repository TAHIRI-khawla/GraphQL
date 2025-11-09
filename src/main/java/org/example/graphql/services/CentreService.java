package org.example.graphql.services;

import org.example.graphql.entities.Centre;
import org.example.graphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {

    @Autowired
    private CentreRepository centreRepository;

    // 🔹 Récupérer tous les centres
    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    // 🔹 Récupérer un centre par son ID
    public Centre getCentre(Long id) {
        return centreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Centre avec id %d non trouvé", id)
                ));
    }

    // 🔹 Ajouter un nouveau centre
    public Centre addCentre(Centre centre) {
        return centreRepository.save(centre);
    }

    // 🔹 Mettre à jour un centre existant
    public Centre updateCentre(Long id, Centre updatedCentre) {
        return centreRepository.findById(id).map(c -> {
            c.setNom(updatedCentre.getNom());
            c.setAdresse(updatedCentre.getAdresse());
            return centreRepository.save(c);
        }).orElseThrow(() -> new RuntimeException(
                String.format("Centre avec id %d non trouvé", id)
        ));
    }

    // 🔹 Supprimer un centre
    public String deleteCentre(Long id) {
        if (centreRepository.existsById(id)) {
            centreRepository.deleteById(id);
            return String.format("Centre %d supprimé avec succès", id);
        }
        return String.format("Centre %d non trouvé", id);
    }
}
