package com.idat.EC01.Controller;

import com.idat.EC01.Model.Pelicula;
import com.idat.EC01.Model.Sala;
import com.idat.EC01.Services.impl.SalaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/sala")
public class SalaController {

    @Autowired
    private SalaServiceImpl service;

    @GetMapping("/listar")
    public List<Sala> getAllSalas() {
        return (List<Sala>) service.listarSalas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> getSalaById(@PathVariable Long id) {
        Optional<Sala> sala= service.salaPorId(id);
        return sala.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/crear")
    public ResponseEntity<Sala> createSala(@RequestBody Sala sala) {
        Sala createSala = service.guardarSala(sala);
        return new ResponseEntity<>(createSala, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> updateSala(@PathVariable Long id, @RequestBody Sala sala) {
        Sala updateSala = service.actSala(id, sala);
        return new ResponseEntity<>(updateSala, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSala(@PathVariable Long id) {
        boolean isDeleted = service.remSala(id);
        if (isDeleted) {
            return ResponseEntity.ok("Sala eliminada con éxito.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sala con ID " + id + " no encontrado.");
        }
    }
}
