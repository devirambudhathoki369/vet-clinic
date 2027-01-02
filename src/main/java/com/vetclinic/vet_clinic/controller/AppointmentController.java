package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Appointment;
import com.vetclinic.vet_clinic.service.ClinicStore;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final ClinicStore clinicStore;

    public AppointmentController(ClinicStore clinicStore) {
        this.clinicStore = clinicStore;
    }

    @Operation(summary = "List all appointments")
    @GetMapping
    public List<Appointment> getAppointments() {
        return clinicStore.getAppointments();
    }

    @Operation(summary = "Get an appointment by ID")
    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable Long id) {
        return clinicStore.getAppointment(id);
    }

    @Operation(summary = "Create an appointment")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Appointment addAppointment(@RequestBody Appointment appointment) {
        return clinicStore.saveAppointment(appointment);
    }

    @Operation(summary = "Update an appointment")
    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        return clinicStore.updateAppointment(id, appointment);
    }

    @Operation(summary = "Delete an appointment")
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        clinicStore.deleteAppointment(id);
    }
}
