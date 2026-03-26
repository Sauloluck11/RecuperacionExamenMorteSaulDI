package com.salesianos.examen_di_springboot.repository;

import com.salesianos.examen_di_springboot.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
}