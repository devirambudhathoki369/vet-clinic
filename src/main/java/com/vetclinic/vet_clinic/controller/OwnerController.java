package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Owner;
import com.vetclinic.vet_clinic.service.ClinicStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/owners")
public class OwnerController {

    private final ClinicStore clinicStore;

    public OwnerController(ClinicStore clinicStore) {
        this.clinicStore = clinicStore;
    }

    @GetMapping
    public List<Owner> getOwners() {
        return clinicStore.getOwners();
    }

    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable Long id) {
        return clinicStore.getOwner(id);
    }

    @PostMapping
    public Owner addOwner(@RequestBody Owner owner) {
        return clinicStore.saveOwner(owner);
    }
}
