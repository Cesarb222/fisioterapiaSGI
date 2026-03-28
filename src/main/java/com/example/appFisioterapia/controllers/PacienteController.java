package com.example.appFisioterapia.controllers;

import com.example.appFisioterapia.models.Paciente;
import com.example.appFisioterapia.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Date;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/")
    public String prueba(Model model, String nombre){
        Paciente p = new Paciente("Cesar","+34 673545599","cesar.m004@gmail.com", new Date());
        pacienteService.insertarPaciente(p);
        model.addAttribute("paciente",p);
        return "prueba";
    }
}
