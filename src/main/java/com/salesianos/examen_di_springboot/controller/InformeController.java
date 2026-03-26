package com.salesianos.examen_di_springboot.controller;

import com.salesianos.examen_di_springboot.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/informes")
public class InformeController {

    private final DoctorService doctorService;

    public InformeController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public String informes(Model model) {
        // Datos para el gráfico polar area (consultorio)
        List<Map<String, Object>> doctoresPorConsultorio = doctorService.obtenerDoctoresPorConsultorio();
        model.addAttribute("doctoresPorConsultorio", doctoresPorConsultorio);

        // Datos para el gráfico de tarta (especialidad)
        List<Map<String, Object>> doctoresPorEspecialidad = doctorService.obtenerDoctoresPorEspecialidad();
        model.addAttribute("doctoresPorEspecialidad", doctoresPorEspecialidad);

        return "informes/graficos";
    }
}