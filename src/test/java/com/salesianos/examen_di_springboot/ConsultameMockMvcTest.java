package com.salesianos.examen_di_springboot;

import com.salesianos.examen_di_springboot.model.Cita;
import com.salesianos.examen_di_springboot.model.Doctor;
import com.salesianos.examen_di_springboot.service.CitaService;
import com.salesianos.examen_di_springboot.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ConsultameMockMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private CitaService citaService;

    // TEST A: Crear doctor + 2 citas + comprobar listado
    @Test
    void testA_flujoCompleto() throws Exception {

        // Crear doctor
        Doctor doctor = new Doctor();
        doctor.setNombre("Dr. House");
        doctor.setEspecialidad("general");
        doctor.setConsultorio("Delicias");

        Doctor guardado = doctorService.guardar(doctor);
        assertThat(guardado.getId()).isNotNull();

        // Crear citas
        Cita c1 = new Cita(guardado, "Paciente 1", LocalDate.now(), "10:00", "Dolor");
        Cita c2 = new Cita(guardado, "Paciente 2", LocalDate.now(), "11:00", "Fiebre");

        citaService.guardar(c1);
        citaService.guardar(c2);

        // Comprobar status 200
        mockMvc.perform(get("/api/doctores/" + guardado.getId()))
                .andExpect(status().isOk());

        // Comprobar que aparece en listado
        mockMvc.perform(get("/api/doctores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.nombre == 'Dr. House')]").exists());
    }

    // TEST B: Crear Mark y Carry desde MVC
    @Test
    void testB_crearDoctoresMVC() throws Exception {

        // Crear Mark
        mockMvc.perform(post("/doctores/guardar")
                        .param("nombre", "Mark")
                        .param("especialidad", "cirugia")
                        .param("consultorio", "Sagasta"))
                .andExpect(status().is3xxRedirection());

        // Crear Carry
        mockMvc.perform(post("/doctores/guardar")
                        .param("nombre", "Carry")
                        .param("especialidad", "otro")
                        .param("consultorio", "Clínico"))
                .andExpect(status().is3xxRedirection());

        // Comprobar en BD
        List<Doctor> mark = doctorService.listarTodos().stream()
                .filter(d -> d.getNombre().equals("Mark")).toList();

        List<Doctor> carry = doctorService.listarTodos().stream()
                .filter(d -> d.getNombre().equals("Carry")).toList();

        assertThat(mark).isNotEmpty();
        assertThat(carry).isNotEmpty();

        // Comprobar por REST
        mockMvc.perform(get("/api/doctores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.nombre == 'Mark')]").exists())
                .andExpect(jsonPath("$[?(@.nombre == 'Carry')]").exists());
    }
}