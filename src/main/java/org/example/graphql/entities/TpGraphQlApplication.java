package org.example.graphql.entities;

import org.example.graphql.entities.Centre;
import org.example.graphql.entities.Etudiant;
import org.example.graphql.enums.Genre;
import org.example.graphql.repositories.CentreRepository;
import org.example.graphql.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpGraphQlApplication implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private CentreRepository centreRepository;

    public static void main(String[] args) {
        SpringApplication.run(TpGraphQlApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Création des centres
        Centre centre1 = Centre.builder()
                .nom("Maarif")
                .adresse("Biranzarane")
                .build();
        centreRepository.save(centre1);

        Centre centre2 = Centre.builder()
                .nom("Oranges")
                .adresse("Oulfa")
                .build();
        centreRepository.save(centre2);

        /// Création d'un étudiant
        Etudiant et1 = Etudiant.builder()  // <-- Utiliser Etudiant, pas Centre.Etudiant
                .nom("Adnani")
                .prenom("Brahim")
                .genre(Genre.HOMME)
                .centre(centre1)
                .build();
        etudiantRepository.save(et1);
    }
}
