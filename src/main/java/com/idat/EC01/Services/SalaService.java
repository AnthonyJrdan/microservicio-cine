package com.idat.EC01.Services;

import com.idat.EC01.Model.Pelicula;
import com.idat.EC01.Model.Sala;

import java.util.Collection;
import java.util.Optional;

public interface SalaService {
    Collection<Sala> listarSalas();
    Optional<Sala> salaPorId(Long id);
    Sala guardarSala(Sala sala);
    Boolean remSala(Long id);
    Sala actSala(Long id, Sala sala);
}
