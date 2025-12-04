package com.isimtourrist.apigestionregions.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.isimtourrist.apigestionregions.model.Region;

public interface RegionRepository extends JpaRepository<Region, Long> {
    // Méthode vide = findAll() suffit
}