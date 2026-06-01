package com.idat.EC01.Controller;

import com.idat.EC01.Model.Asiento;
import com.idat.EC01.Services.impl.AsientoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/asiento")
public class AsientoController {

    @Autowired
    private AsientoServiceImpl service;

    @GetMapping("/listar")
    public List<Asiento>getAllAsientos(){
        return(List<Asiento>) service.listarAsientos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asiento>getAsientoById(@PathVariable Long id){
        Optional<Asiento>asiento=service.asientoPorId(id);
        return asiento.map(value->new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(()-> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/crear")
    public ResponseEntity<Asiento>createAsiento(@RequestBody Asiento asiento){
        Asiento createasiento=service.guardarAsiento(asiento);
        return new ResponseEntity<>(createasiento,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asiento>updateAsiento(@PathVariable Long id, @RequestBody Asiento asiento){
        Asiento updateasiento=service.actAsiento(id,asiento);
        return new ResponseEntity<>(updateasiento,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>deleteAsiento(@PathVariable Long id) {
        boolean isDeleted = service.remAsiento(id);
        if (isDeleted) {
            return ResponseEntity.ok("Asiento eliminado con éxito.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Asiento con ID " + id + " no encontrado.");
        }
    }
}
