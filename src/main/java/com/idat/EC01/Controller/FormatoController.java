package com.idat.EC01.Controller;

import com.idat.EC01.Model.Categoria;
import com.idat.EC01.Model.Formato;
import com.idat.EC01.Services.impl.FormatoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/formato")
public class FormatoController {

    @Autowired
    private FormatoServiceImpl service;

    @GetMapping("/listar")
    public List<Formato> getAllFormatos() {
        return (List<Formato>) service.listarFormatos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Formato> getFormatoById(@PathVariable Long id) {
        Optional<Formato> formato = service.formatoPorId(id);
        return formato.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/crear")
    public ResponseEntity<Formato> createFormato(@RequestBody Formato formato) {
        Formato createFormato = service.guardarFormato(formato);
        return new ResponseEntity<>(createFormato, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Formato> updateFormato(@PathVariable Long id, @RequestBody Formato formato) {
        Formato updateFormato = service.actFormato(id, formato);
        return new ResponseEntity<>(updateFormato, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFormato(@PathVariable Long id) {
        boolean isDeleted = service.remFormato(id);
        if (isDeleted) {
            return ResponseEntity.ok("Formato eliminado con éxito.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Formato con ID " + id + " no encontrado.");
        }
    }
}

