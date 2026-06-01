package com.idat.EC01.Services;

import com.idat.EC01.Model.Categoria;

import java.util.Collection;
import java.util.Optional;

public interface CategoriaService {
    Collection<Categoria> listarCategorias();
    Optional<Categoria> categoriaPorId(Long id);
    Categoria guardarCategoria(Categoria categoria);
    Boolean remCategoria(Long id);
    Categoria actCategoria(Long id, Categoria categoria);
}
