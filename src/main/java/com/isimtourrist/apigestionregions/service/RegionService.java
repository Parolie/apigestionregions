package com.isimtourrist.apigestionregions.service;



import com.isimtourrist.apigestionregions.model.Region;
import com.isimtourrist.apigestionregions.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegionService {

    private final RegionRepository regionRepository;  // Injection correcte

    // AJOUTER une région
    public Region save(Region region) {
        return regionRepository.save(region);
    }

    // MODIFIER une région
    public Region update(Long id, Region regionDetails) {
        Region region = regionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Région non trouvée avec l'id : " + id));

        region.setCodeRegion(regionDetails.getCodeRegion());
        region.setNom(regionDetails.getNom());
        region.setActiviteDominante(regionDetails.getActiviteDominante());
        region.setSuperficie(regionDetails.getSuperficie());
        region.setPopulation(regionDetails.getPopulation());
        region.setAnneePopulation(regionDetails.getAnneePopulation());
        region.setLangueMajoritaire(regionDetails.getLangueMajoritaire());
        region.setPays(regionDetails.getPays());

        return regionRepository.save(region);
    }

    // SUPPRIMER
    public void delete(Long id) {
        regionRepository.deleteById(id);
    }

    // LISTE COMPLÈTE AVEC PAYS
    public List<Region> findAllWithPays() {
        return regionRepository.findAll();
    }

    // LISTE SIMPLE SANS DÉTAILS PAYS (même requête suffit pour le TP)
    public List<Region> findAllSimple() {
        return regionRepository.findAll();
    }
}