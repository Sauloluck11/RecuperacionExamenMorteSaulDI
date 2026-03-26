package com.salesianos.examen_di_springboot.service;

import com.salesianos.examen_di_springboot.model.Doctor;
import com.salesianos.examen_di_springboot.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> listarTodos() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> obtenerPorId(Long id) {
        return doctorRepository.findById(id);
    }

    public Doctor guardar(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public void eliminar(Long id) {
        doctorRepository.deleteById(id);
    }

    public List<Map<String, Object>> obtenerDoctoresPorConsultorio() {
        return doctorRepository.countDoctoresPorConsultorio();
    }

    public List<Map<String, Object>> obtenerDoctoresPorEspecialidad() {
        return doctorRepository.countDoctoresPorEspecialidad();
    }
}