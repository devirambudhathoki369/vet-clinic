package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Owner;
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
@RequestMapping("/owners")
public class OwnerController {

    private final ClinicStore clinicStore;

    public OwnerController(ClinicStore clinicStore) {
        this.clinicStore = clinicStore;
    }

    @Operation(summary = "List all owners")
    @GetMapping
    public List<Owner> getOwners() {
        return clinicStore.getOwners();
    }

    @Operation(summary = "Get an owner by ID")
    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable Long id) {
        return clinicStore.getOwner(id);
    }

    @Operation(summary = "Create an owner")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Owner addOwner(@RequestBody Owner owner) {
        return clinicStore.saveOwner(owner);
    }

    @Operation(summary = "Update an owner")
    @PutMapping("/{id}")
    public Owner updateOwner(@PathVariable Long id, @RequestBody Owner owner) {
        return clinicStore.updateOwner(id, owner);
    }

    @Operation(summary = "Delete an owner")
    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable Long id) {
        clinicStore.deleteOwner(id);
    }
}
