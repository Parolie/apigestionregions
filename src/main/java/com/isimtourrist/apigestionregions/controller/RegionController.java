package com.isimtourrist.apigestionregions.controller;



import com.isimtourrist.apigestionregions.model.Region;
import com.isimtourrist.apigestionregions.service.RegionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/regions")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RegionController {

    private final RegionService regionService;

    // Ajouter une région
    @PostMapping
    public ResponseEntity<Region> ajouterRegion(@RequestBody Region region) {
        return ResponseEntity.ok(regionService.save(region));
    }

    // Modifier une région
    @PutMapping("/{id}")
    public ResponseEntity<Region> modifierRegion(@PathVariable Long id, @RequestBody Region region) {
        return ResponseEntity.ok(regionService.update(id, region));
    }

    // Supprimer une région
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerRegion(@PathVariable Long id) {
        regionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Liste complète des régions AVEC le pays
    @GetMapping
    public ResponseEntity<List<Region>> listerRegionsAvecPays() {
        return ResponseEntity.ok(regionService.findAllWithPays());
    }

    // Liste des régions SANS détails du pays (simple)
    @GetMapping("/simple")
    public ResponseEntity<List<Region>> listerRegionsSimple() {
        return ResponseEntity.ok(regionService.findAllSimple());
    }
}