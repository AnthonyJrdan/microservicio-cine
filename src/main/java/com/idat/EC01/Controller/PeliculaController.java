package com.idat.EC01.Controller;

import com.idat.EC01.Model.Formato;
import com.idat.EC01.Model.Pelicula;
import com.idat.EC01.Services.impl.PeliculaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pelicula")
public class PeliculaController {

    @Autowired
    private PeliculaServiceImpl service;

    @GetMapping("/listar")
    public List<Pelicula> getAllPeliculas() {
        return (List<Pelicula>) service.listarPeliculas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> getPeliculaById(@PathVariable Long id) {
        Optional<Pelicula> pelicula= service.peliculaPorId(id);
        return pelicula.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/crear")
    public ResponseEntity<Pelicula> createPelicula(@RequestBody Pelicula pelicula) {
        Pelicula createPelicula = service.guardarPelicula(pelicula);
        return new ResponseEntity<>(createPelicula, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> updatePelicula(@PathVariable Long id, @RequestBody Pelicula pelicula) {
        Pelicula updatePelicula = service.actPelicula(id, pelicula);
        return new ResponseEntity<>(updatePelicula, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePelicula(@PathVariable Long id) {
        boolean isDeleted = service.remPelicula(id);
        if (isDeleted) {
            return ResponseEntity.ok("Pelicula eliminada con éxito.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pelicula con ID " + id + " no encontrado.");
        }
    }
}
