package com.example.appFisioterapia.repositories;

import com.example.appFisioterapia.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPacienteRepository extends JpaRepository<Paciente,Long> {

}
