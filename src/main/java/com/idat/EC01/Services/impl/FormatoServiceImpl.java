package com.idat.EC01.Services.impl;

import com.idat.EC01.Model.Formato;
import com.idat.EC01.Repository.FormatoRepository;
import com.idat.EC01.Services.FormatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class FormatoServiceImpl implements FormatoService {

    @Autowired
    private FormatoRepository formatoRepositoy;

    @Override
    public Collection<Formato> listarFormatos() {
        return (Collection<Formato>) formatoRepositoy.findAll();
    }

    @Override
    public Optional<Formato> formatoPorId(Long id) {
        return formatoRepositoy.findById(id);
    }

    @Override
    public Formato guardarFormato(Formato formato) {
        return formatoRepositoy.save(formato);
    }

    @Override
    public Boolean remFormato(Long id) {
        Optional<Formato> formato = formatoRepositoy.findById(id);
        if (formato.isPresent()) {
            formatoRepositoy.delete(formato.get());
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Formato actFormato(Long id, Formato formato) {
        Optional<Formato> existingFormato = formatoRepositoy.findById(id);
        if (existingFormato.isPresent()) {
            Formato updateFormato = existingFormato.get();
            updateFormato.setNombre(formato.getNombre());
            updateFormato.setDescripcion(formato.getDescripcion());
            updateFormato.setEstado(formato.getEstado());
            return formatoRepositoy.save(updateFormato);
        } else {
            throw new RuntimeException("Formato no encontrado");
        }
    }
}
