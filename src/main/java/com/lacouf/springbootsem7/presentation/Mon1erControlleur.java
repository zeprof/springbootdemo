package com.lacouf.springbootsem7.presentation;

import com.lacouf.springbootsem7.modele.Prof;
import com.lacouf.springbootsem7.service.DemoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Mon1erControlleur {

    private final DemoService demoService;

    public Mon1erControlleur(DemoService demoService) {
        this.demoService = demoService;
    }

    @PostMapping("/saveProf")
    public ResponseEntity<Prof> saveProf(@RequestBody Prof prof) {
        Prof prof1 = demoService.saveProf(prof.getFirstName(), prof.getLastName(), prof.getEmail(),
                prof.getAge(), prof.getDateOfBirth(), prof.isActive());
        return ResponseEntity.ok(prof1);
    }

    @GetMapping("/profs")
    public ResponseEntity<Iterable<Prof>> findAllProfs() {
        Iterable<Prof> profs = demoService.findAllProfs();
        return ResponseEntity.ok(profs);
    }
}
