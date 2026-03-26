package com.salesianos.examen_di_springboot.controller;

import com.salesianos.examen_di_springboot.model.Doctor;
import com.salesianos.examen_di_springboot.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doctores")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("doctores", doctorService.listarTodos());
        return "doctores/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctores/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.obtenerPorId(id).orElse(null);
        if (doctor == null) {
            return "redirect:/doctores";
        }
        model.addAttribute("doctor", doctor);
        return "doctores/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Doctor doctor, RedirectAttributes redirectAttributes) {
        try {
            doctorService.guardar(doctor);
            redirectAttributes.addFlashAttribute("mensaje", "Doctor guardado correctamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al guardar el doctor");
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/doctores";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            doctorService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensaje", "Doctor eliminado correctamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el doctor");
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/doctores";
    }
}