package com.idat.EC01.Services.impl;

import com.idat.EC01.Model.Asiento;
import com.idat.EC01.Model.Categoria;
import com.idat.EC01.Repository.CategoriaRepository;
import com.idat.EC01.Services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public Collection<Categoria> listarCategorias() {
        return (Collection<Categoria>) categoriaRepository.findAll();
    }

    @Override
    public Optional<Categoria> categoriaPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    @Override
    public Categoria guardarCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public Boolean remCategoria(Long id) {
        Optional<Categoria>categoria=categoriaRepository.findById(id);
        if(categoria.isPresent()){
            categoriaRepository.delete(categoria.get());
            return true;
        }else {
            return false;
        }
    }

    @Override
    public Categoria actCategoria(Long id, Categoria categoria) {
        Optional<Categoria>existingCategoria=categoriaRepository.findById(id);
        if(existingCategoria.isPresent()){
            Categoria updateCategoria=existingCategoria.get();
            updateCategoria.setNombre(categoria.getNombre());
            updateCategoria.setDescripcion(categoria.getDescripcion());
            updateCategoria.setEstado(categoria.getEstado());
            return categoriaRepository.save(updateCategoria);
        }else {
            throw new RuntimeException("Categoria no encontrada");
        }
    }
}
