package com.idat.EC01.Services.impl;

import com.idat.EC01.Model.Pelicula;
import com.idat.EC01.Repository.PeliculaRepository;
import com.idat.EC01.Services.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public class PeliculaServiceImpl implements PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @Override
    public Collection<Pelicula> listarPeliculas() {
        return (Collection<Pelicula>) peliculaRepository.findAll();
    }

    @Override
    public Optional<Pelicula> peliculaPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    @Override
    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @Override
    public Boolean remPelicula(Long id) {
        Optional<Pelicula> pelicula = peliculaRepository.findById(id);
        if (pelicula.isPresent()) {
            peliculaRepository.delete(pelicula.get());
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Pelicula actPelicula(Long id, Pelicula pelicula) {
        Optional<Pelicula> existingPelicula = peliculaRepository.findById(id);
        if (existingPelicula.isPresent()) {
            Pelicula updatePelicula = existingPelicula.get();
            updatePelicula.setTitulo(pelicula.getTitulo());
            updatePelicula.setDescripcion(pelicula.getDescripcion());
            updatePelicula.setClasificacion(pelicula.getClasificacion());
            updatePelicula.setDuracion(pelicula.getDuracion());
            updatePelicula.setFechaEstreno(pelicula.getFechaEstreno());
            updatePelicula.setEstado(pelicula.getEstado());
            return peliculaRepository.save(updatePelicula);
        } else {
            throw new RuntimeException("Pelicula no encontrada");
        }
    }
}
