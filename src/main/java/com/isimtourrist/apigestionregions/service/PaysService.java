package com.isimtourrist.apigestionregions.service;



import com.isimtourrist.apigestionregions.model.Pays;
import com.isimtourrist.apigestionregions.repository.PaysRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaysService {

    private final PaysRepository paysRepository;

    public Pays save(Pays pays) {
        return paysRepository.save(pays);
    }

    public List<Pays> findAll() {
        return paysRepository.findAll();
    }
}