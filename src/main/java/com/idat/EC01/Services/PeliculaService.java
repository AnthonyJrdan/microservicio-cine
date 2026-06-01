package com.idat.EC01.Services;

import com.idat.EC01.Model.Pelicula;

import java.util.Collection;
import java.util.Optional;

public interface PeliculaService {
    Collection<Pelicula> listarPeliculas();
    Optional<Pelicula> peliculaPorId(Long id);
    Pelicula guardarPelicula(Pelicula pelicula);
    Boolean remPelicula(Long id);
    Pelicula actPelicula(Long id, Pelicula pelicula);
}
