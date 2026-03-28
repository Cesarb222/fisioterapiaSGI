package com.example.appFisioterapia.services;

import com.example.appFisioterapia.models.Paciente;
import com.example.appFisioterapia.repositories.IPacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PacienteService  {

    private final IPacienteRepository pacienteRepository;

    public PacienteService(IPacienteRepository pacienteRepository){
        this.pacienteRepository = pacienteRepository;
    }

    public void insertarPaciente(Paciente paciente){
        if (paciente!=null) pacienteRepository.save(paciente);
        else throw new RuntimeException("El paciente es null");
    }
}
