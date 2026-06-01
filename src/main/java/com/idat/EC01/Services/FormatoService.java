package com.idat.EC01.Services;

import com.idat.EC01.Model.Asiento;
import com.idat.EC01.Model.Formato;

import java.util.Collection;
import java.util.Optional;

public interface FormatoService {
    Collection<Formato> listarFormatos();
    Optional<Formato> formatoPorId(Long id);
    Formato guardarFormato(Formato formato);
    Boolean remFormato(Long id);
    Formato actFormato(Long id, Formato formato);
}
