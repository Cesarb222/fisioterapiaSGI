package com.example.appFisioterapia.models;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "tratamientos")
public class Tratamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "precio")
    private Double precio;
    @Column(name = "duracion_minutos")
    private int duracionMin;

    public Tratamiento(int id, String nombre, Double precio, int duracionMin) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.duracionMin = duracionMin;
    }

    public Tratamiento(String nombre, Double precio, int duracionMin) {
        this.nombre = nombre;
        this.precio = precio;
        this.duracionMin = duracionMin;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }
}
