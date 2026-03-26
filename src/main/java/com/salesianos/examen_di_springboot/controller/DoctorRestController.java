package com.salesianos.examen_di_springboot.controller;

import com.salesianos.examen_di_springboot.model.Doctor;
import com.salesianos.examen_di_springboot.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctores")
public class DoctorRestController {

    private final DoctorService doctorService;

    public DoctorRestController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Listar todos los doctores
    @GetMapping
    public ResponseEntity<List<Doctor>> listarTodos() {
        List<Doctor> doctores = doctorService.listarTodos();
        return ResponseEntity.ok(doctores);
    }

    // Obtener un doctor por ID
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> obtenerPorId(@PathVariable Long id) {
        return doctorService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear un nuevo doctor
    @PostMapping
    public ResponseEntity<Doctor> crear(@RequestBody Doctor doctor) {
        Doctor doctorGuardado = doctorService.guardar(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorGuardado);
    }

    // Actualizar un doctor existente
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> actualizar(@PathVariable Long id, @RequestBody Doctor doctor) {
        return doctorService.obtenerPorId(id)
                .map(doctorExistente -> {
                    doctor.setId(id);
                    Doctor doctorActualizado = doctorService.guardar(doctor);
                    return ResponseEntity.ok(doctorActualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar un doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return doctorService.obtenerPorId(id)
                .map(doctor -> {
                    doctorService.eliminar(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}