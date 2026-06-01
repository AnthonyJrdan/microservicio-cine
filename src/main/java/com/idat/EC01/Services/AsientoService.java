package com.idat.EC01.Services;

import com.idat.EC01.Model.Asiento;

import java.util.Collection;
import java.util.Optional;

public interface AsientoService {
    Collection<Asiento>listarAsientos();
    Optional<Asiento>asientoPorId(Long id);
    Asiento guardarAsiento(Asiento asiento);
    Boolean remAsiento(Long id);
    Asiento actAsiento(Long id, Asiento asiento);
}
