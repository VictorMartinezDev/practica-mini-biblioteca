package com.practica.minibook.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "prestamos")
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private Libro libro;
    @Column(name = "fecha_prestamo")
    private LocalDate fechaPrestamo;
    @Column(name = "nombre_usuario")
    private String nombreUsuario;

    public Prestamo() {}

    public Prestamo(Libro libro, String nombreUsuario) {
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.nombreUsuario = nombreUsuario;
    }
}
