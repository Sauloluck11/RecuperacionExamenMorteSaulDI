package com.salesianos.examen_di_springboot.repository;

import com.salesianos.examen_di_springboot.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    
    // Consulta para obtener el conteo de doctores por consultorio
    @Query("SELECT d.consultorio as consultorio, COUNT(d) as cantidad FROM Doctor d GROUP BY d.consultorio")
    List<Map<String, Object>> countDoctoresPorConsultorio();
    
    // Consulta para obtener el conteo de doctores por especialidad
    @Query("SELECT d.especialidad as especialidad, COUNT(d) as cantidad FROM Doctor d GROUP BY d.especialidad")
    List<Map<String, Object>> countDoctoresPorEspecialidad();
}