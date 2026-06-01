package com.idat.EC01.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "formatos")
public class Formato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_formato")
    private Long id;

    @Column(name = "nombre_formato", nullable = false)
    private String nombre;

    @Column(name = "descripcion", length = 255, columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "estado", nullable = false)
    private Boolean estado;

    @JsonIgnore
    @OneToMany(mappedBy = "formato")
    private List<Sala> salas;

    public Formato() {
    }

    public Formato(String nombre, String descripcion, Boolean estado, Long id) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Formato{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", estado=" + estado +
                '}';
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}
