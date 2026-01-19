package com.notary.controller;

import com.notary.domain.ActeNotarie;
import com.notary.service.ActeNotarieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actes")
public class ActeNotarieController {

    private final ActeNotarieService acteNotarieService;

    @Autowired
    public ActeNotarieController(ActeNotarieService acteNotarieService) {
        this.acteNotarieService = acteNotarieService;
    }

    @PostMapping
    public ResponseEntity<ActeNotarie> createActe(@RequestBody ActeNotarie acte) {
        return ResponseEntity.ok(acteNotarieService.createActe(acte));
    }

    @GetMapping
    public ResponseEntity<List<ActeNotarie>> getAllActes() {
        return ResponseEntity.ok(acteNotarieService.getAllActes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActeNotarie> getActeById(@PathVariable Long id) {
        return acteNotarieService.getActeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
