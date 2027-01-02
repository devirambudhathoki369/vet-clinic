package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Vet;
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
@RequestMapping("/vets")
public class VetController {

    private final ClinicStore clinicStore;

    public VetController(ClinicStore clinicStore) {
        this.clinicStore = clinicStore;
    }

    @Operation(summary = "List all vets")
    @GetMapping
    public List<Vet> getVets() {
        return clinicStore.getVets();
    }

    @Operation(summary = "Get a vet by ID")
    @GetMapping("/{id}")
    public Vet getVet(@PathVariable Long id) {
        return clinicStore.getVet(id);
    }

    @Operation(summary = "Create a vet")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vet addVet(@RequestBody Vet vet) {
        return clinicStore.saveVet(vet);
    }

    @Operation(summary = "Update a vet")
    @PutMapping("/{id}")
    public Vet updateVet(@PathVariable Long id, @RequestBody Vet vet) {
        return clinicStore.updateVet(id, vet);
    }

    @Operation(summary = "Delete a vet")
    @DeleteMapping("/{id}")
    public void deleteVet(@PathVariable Long id) {
        clinicStore.deleteVet(id);
    }
}
