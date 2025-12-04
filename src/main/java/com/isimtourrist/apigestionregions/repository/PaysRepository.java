package com.isimtourrist.apigestionregions.repository;


import com.isimtourrist.apigestionregions.model.Pays;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PaysRepository extends JpaRepository<Pays, Long> {
    Optional<Pays> findByNom(String nom); // Pour vérifier si Mali existe déjà
}