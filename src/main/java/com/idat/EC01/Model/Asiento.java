package com.idat.EC01.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "asientos")
public class Asiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asiento")
    private Long id;

    @Column(name = "fila", nullable = false, length = 10)
    private String fila;

    @Column(name = "numero", nullable = false)
    private Integer numero;

    @Column(name = "tipo", nullable = false)
    private String tipo;

    @Column(name = "estado", nullable = false)
    private Boolean estado;

    public Asiento() {
    }

    @ManyToOne
    @JoinColumn(name = "id_sala", nullable = false)
    private Sala sala;

    public Asiento(Long id, String fila, Integer numero, String tipo, Boolean estado) {
        this.id = id;
        this.fila = fila;
        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Asiento{" +
                "id=" + id +
                ", fila='" + fila + '\'' +
                ", numero=" + numero +
                ", tipo='" + tipo + '\'' +
                ", estado=" + estado +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
}
