package com.idat.EC01.Services.impl;

import com.idat.EC01.Model.Sala;
import com.idat.EC01.Repository.SalaRepository;
import com.idat.EC01.Services.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public class SalaServiceImpl implements SalaService {

    @Autowired
    private SalaRepository salaRepository;

    @Override
    public Collection<Sala> listarSalas() {
        return (List<Sala>) salaRepository.findAll();
    }

    @Override
    public Optional<Sala> salaPorId(Long id) {
        return salaRepository.findById(id);
    }

    @Override
    public Sala guardarSala(Sala sala) {
        return salaRepository.save(sala);
    }

    @Override
    public Boolean remSala(Long id) {
        Optional<Sala> sala = salaRepository.findById(id);
        if (sala.isPresent()) {
            salaRepository.delete(sala.get());
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Sala actSala(Long id, Sala sala) {
        Optional<Sala> existingSala = salaRepository.findById(id);
        if (existingSala.isPresent()) {
            Sala updateSala = existingSala.get();
            updateSala.setNombre(sala.getNombre());
            updateSala.setCapacidad(sala.getCapacidad());
            updateSala.setEstado(sala.getEstado());
            return salaRepository.save(updateSala);
        } else {
            throw new RuntimeException("Sala no encontrada");
        }
    }
}
