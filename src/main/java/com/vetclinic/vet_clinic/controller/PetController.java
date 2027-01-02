package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Pet;
import com.vetclinic.vet_clinic.service.ClinicStore;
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
@RequestMapping("/pets")
public class PetController {

    private final ClinicStore clinicStore;

    public PetController(ClinicStore clinicStore) {
        this.clinicStore = clinicStore;
    }

    @GetMapping
    public List<Pet> getPets() {
        return clinicStore.getPets();
    }

    @GetMapping("/{id}")
    public Pet getPet(@PathVariable Long id) {
        return clinicStore.getPet(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pet addPet(@RequestBody Pet pet) {
        return clinicStore.savePet(pet);
    }

    @PutMapping("/{id}")
    public Pet updatePet(@PathVariable Long id, @RequestBody Pet pet) {
        return clinicStore.updatePet(id, pet);
    }

    @DeleteMapping("/{id}")
    public void deletePet(@PathVariable Long id) {
        clinicStore.deletePet(id);
    }
}
