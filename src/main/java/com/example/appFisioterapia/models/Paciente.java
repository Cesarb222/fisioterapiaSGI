package com.example.appFisioterapia.models;

import jakarta.persistence.*;

import javax.xml.crypto.Data;
import java.util.Date;
@Entity
@Table(name = "pacientes")
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "telefono" )
    private String telefono;
    @Column(name = "email",unique = true )
    private String email;
    @Column(name = "fecha_alta" )
    private Date fecha_alta;

    public Paciente(int id, String nombre, String telefono, String email, Date fecha_alta) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.fecha_alta = fecha_alta;
    }

    public Paciente(String nombre, String telefono, String email, Date fecha_alta) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.fecha_alta = fecha_alta;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getFecha_alta() {
        return fecha_alta;
    }

    public void setFecha_alta(Date fecha_alta) {
        this.fecha_alta = fecha_alta;
    }
}
