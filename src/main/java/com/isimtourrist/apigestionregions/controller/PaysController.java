package com.isimtourrist.apigestionregions.controller;



import com.isimtourrist.apigestionregions.model.Pays;
import com.isimtourrist.apigestionregions.service.PaysService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pays")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PaysController {

    private final PaysService paysService;

    @PostMapping
    public ResponseEntity<Pays> ajouterPays(@RequestBody Pays pays) {
        return ResponseEntity.ok(paysService.save(pays));
    }

    @GetMapping
    public ResponseEntity<List<Pays>> listerPays() {
        return ResponseEntity.ok(paysService.findAll());
    }
}