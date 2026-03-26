package com.salesianos.examen_di_springboot.controller;

import com.salesianos.examen_di_springboot.model.Cita;
import com.salesianos.examen_di_springboot.model.Doctor;
import com.salesianos.examen_di_springboot.service.CitaService;
import com.salesianos.examen_di_springboot.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;
    private final DoctorService doctorService;

    public CitaController(CitaService citaService, DoctorService doctorService) {
        this.citaService = citaService;
        this.doctorService = doctorService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("citas", citaService.listarTodas());
        return "citas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("doctores", doctorService.listarTodos());
        return "citas/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Cita cita = citaService.obtenerPorId(id).orElse(null);
        if (cita == null) {
            return "redirect:/citas";
        }
        model.addAttribute("cita", cita);
        model.addAttribute("doctores", doctorService.listarTodos());
        return "citas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cita cita,
                          @RequestParam("doctorId") Long doctorId,
                          RedirectAttributes redirectAttributes) {
        try {
            Doctor doctor = doctorService.obtenerPorId(doctorId).orElse(null);
            if (doctor == null) {
                redirectAttributes.addFlashAttribute("mensaje", "Doctor no encontrado");
                redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
                return "redirect:/citas";
            }
            cita.setDoctor(doctor);
            citaService.guardar(cita);
            redirectAttributes.addFlashAttribute("mensaje", "Cita guardada correctamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al guardar la cita");
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/citas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            citaService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensaje", "Cita eliminada correctamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar la cita");
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/citas";
    }
}