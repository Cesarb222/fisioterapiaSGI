package com.example.appFisioterapia.controllers;

import com.example.appFisioterapia.DTO.PacienteDTO;
import com.example.appFisioterapia.models.Paciente;
import com.example.appFisioterapia.services.PacienteService;
import com.example.appFisioterapia.util.formularios.FormClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/new")
    public String prueba(Model model, String nombre){
        List<String> frutas = new ArrayList<>();
        frutas.add("peras");frutas.add("manzanas");frutas.add("melocotones");
        List<FormClass> listaddPaciente = new ArrayList<FormClass>();
        listaddPaciente.add(new FormClass("nombre","Nombre",null,true,FormClass.methods.get("ADD"),FormClass.types.get("STRING"),"/pacientes/add","PacienteDTO"));
        listaddPaciente.add(new FormClass("telefono","Telefono",null,true,FormClass.methods.get("ADD"),FormClass.types.get("STRING"),"/pacientes/add","PacienteDTO"));
        listaddPaciente.add(new FormClass("email","Email",null,true,FormClass.methods.get("ADD"),FormClass.types.get("EMAIL"),"/pacientes/add","PacienteDTO"));
       // listaddPaciente.add(new FormClass("list","frutas",null,true,FormClass.methods.get("ADD"),FormClass.types.get("EMAIL"),frutas,"/pacientes/add"));
        model.addAttribute("form",listaddPaciente);
        return "prueba";
    }

    @PostMapping("/add")
    public String addUsers(Model model, PacienteDTO pacienteDTO){
        pacienteService.insertarPaciente(new Paciente(
                pacienteDTO.getNombre(),
                pacienteDTO.getTelefono(),
                pacienteDTO.getEmail(),
                new Date()
                ));

        return "redirect:/pacientes";
    }
}
