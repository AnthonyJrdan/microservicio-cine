package com.idat.EC01.Controller;

import com.idat.EC01.Model.Categoria;
import com.idat.EC01.Services.impl.CategoriaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaServiceImpl service;

    @GetMapping("/listar")
    public List<Categoria> getAllCategorias() {
        return (List<Categoria>) service.listarCategorias();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> getCategoriaById(@PathVariable Long id) {
        Optional<Categoria> categoria = service.categoriaPorId(id);
        return categoria.map(value ->new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(()-> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/crear")
    public ResponseEntity<Categoria> createCategoria(@RequestBody Categoria categoria) {
        Categoria createCategoria = service.guardarCategoria(categoria);
        return new ResponseEntity<>(createCategoria, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> updateCategoria(@PathVariable Long id, @RequestBody Categoria categoria) {
        Categoria updateCategoria = service.actCategoria(id, categoria);
        return new ResponseEntity<>(updateCategoria, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategoria(@PathVariable Long id) {
        boolean isDeleted = service.remCategoria(id);
        if (isDeleted) {
            return ResponseEntity.ok("Categoria eliminada con éxito.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Categoria con ID " + id + " no encontrado.");
        }
    }


}
