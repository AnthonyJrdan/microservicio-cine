package com.idat.EC01;

import com.idat.EC01.Model.Usuario;
import com.idat.EC01.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.findByUsername("admin").isEmpty()) {
            Usuario admin = new Usuario("admin", passwordEncoder.encode("123456"), "ADMIN");
            usuarioRepository.save(admin);
            System.out.println("Usuario admin creado con contraseña: 123456");
        }
    }
}
