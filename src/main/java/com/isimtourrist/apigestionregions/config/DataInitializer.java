package com.isimtourrist.apigestionregions.config;

import com.isimtourrist.apigestionregions.model.Pays;
import com.isimtourrist.apigestionregions.repository.PaysRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PaysRepository paysRepository;

    public DataInitializer(PaysRepository paysRepository) {
        this.paysRepository = paysRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (paysRepository.findByNom("Mali").isEmpty()) {
            Pays mali = Pays.builder().nom("Mali").build();
            paysRepository.save(mali);
            System.out.println("Pays Mali créé automatiquement (ID = 1)");
        }
    }
}