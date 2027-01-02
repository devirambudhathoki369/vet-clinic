package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Owner;
import com.vetclinic.vet_clinic.model.Pet;
import com.vetclinic.vet_clinic.model.Vet;
import com.vetclinic.vet_clinic.service.ClinicStore;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PetAndVetControllerTest {

    @Test
    void createsAPet() {
        ClinicStore store = new ClinicStore();
        store.saveOwner(new Owner(null, "Sita", "9800000000", "sita@example.com"));
        PetController controller = new PetController(store);
        Pet pet = new Pet(1L, "Bruno", "Dog", LocalDate.of(2020, 5, 1), 1L);

        controller.addPet(pet);

        assertEquals(pet, controller.getPet(1L));
    }

    @Test
    void createsAVet() {
        VetController controller = new VetController(new ClinicStore());
        Vet vet = new Vet(1L, "Dr Rai", "Surgery");

        controller.addVet(vet);

        assertEquals(vet, controller.getVet(1L));
    }
}
