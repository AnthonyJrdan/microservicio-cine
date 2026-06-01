package com.idat.EC01.Services.impl;

import com.idat.EC01.Model.Asiento;
import com.idat.EC01.Repository.AsientoRepository;
import com.idat.EC01.Services.AsientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class AsientoServiceImpl implements AsientoService {

    @Autowired
    private AsientoRepository asientoRepository;

    @Override
    public Collection<Asiento> listarAsientos() {
        return (Collection<Asiento>) asientoRepository.findAll();
    }

    @Override
    public Optional<Asiento> asientoPorId(Long id) {
        return asientoRepository.findById(id);
    }

    @Override
    public Asiento guardarAsiento(Asiento asiento) {
        return asientoRepository.save(asiento);
    }

    @Override
    public Boolean remAsiento(Long id) {
        Optional<Asiento>asiento=asientoRepository.findById(id);
        if(asiento.isPresent()){
            asientoRepository.delete(asiento.get());
            return true;
        }else {
            return false;
        }
    }

    @Override
    public Asiento actAsiento(Long id, Asiento asiento) {
        Optional<Asiento>existingAsiento=asientoRepository.findById(id);
        if(existingAsiento.isPresent()){
            Asiento updateAsiento=existingAsiento.get();
            updateAsiento.setFila(asiento.getFila());
            updateAsiento.setNumero(asiento.getNumero());
            updateAsiento.setTipo(asiento.getTipo());
            updateAsiento.setEstado(asiento.getEstado());
            return asientoRepository.save(updateAsiento);
        }else {
            throw new RuntimeException("Asiento no encontrado");
        }
    }
}
