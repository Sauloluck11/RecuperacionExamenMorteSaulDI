package com.salesianos.examen_di_springboot.controller;

import com.salesianos.examen_di_springboot.model.Cita;
import com.salesianos.examen_di_springboot.model.Doctor;
import com.salesianos.examen_di_springboot.service.CitaService;
import com.salesianos.examen_di_springboot.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaRestController {

    private final CitaService citaService;
    private final DoctorService doctorService;

    public CitaRestController(CitaService citaService, DoctorService doctorService) {
        this.citaService = citaService;
        this.doctorService = doctorService;
    }

    // Listar todas las citas
    @GetMapping
    public ResponseEntity<List<Cita>> listarTodas() {
        List<Cita> citas = citaService.listarTodas();
        return ResponseEntity.ok(citas);
    }

    // Obtener una cita por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtenerPorId(@PathVariable Long id) {
        return citaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear una nueva cita
    @PostMapping
    public ResponseEntity<Cita> crear(@RequestBody Cita cita) {
        // Validar que el doctor existe
        if (cita.getDoctor() == null || cita.getDoctor().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        
        Doctor doctor = doctorService.obtenerPorId(cita.getDoctor().getId()).orElse(null);
        if (doctor == null) {
            return ResponseEntity.badRequest().build();
        }
        
        cita.setDoctor(doctor);
        Cita citaGuardada = citaService.guardar(cita);
        return ResponseEntity.status(HttpStatus.CREATED).body(citaGuardada);
    }

    // Actualizar una cita existente
    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizar(@PathVariable Long id, @RequestBody Cita cita) {
        return citaService.obtenerPorId(id)
                .map(citaExistente -> {
                    cita.setId(id);
                    
                    // Validar que el doctor existe
                    if (cita.getDoctor() != null && cita.getDoctor().getId() != null) {
                        Doctor doctor = doctorService.obtenerPorId(cita.getDoctor().getId()).orElse(null);
                        if (doctor != null) {
                            cita.setDoctor(doctor);
                        }
                    }
                    
                    Cita citaActualizada = citaService.guardar(cita);
                    return ResponseEntity.ok(citaActualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar una cita
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return citaService.obtenerPorId(id)
                .map(cita -> {
                    citaService.eliminar(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}