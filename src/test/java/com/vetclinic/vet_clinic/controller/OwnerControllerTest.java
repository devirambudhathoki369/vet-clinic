package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Owner;
import com.vetclinic.vet_clinic.service.ClinicStore;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OwnerControllerTest {

    @Test
    void createsAndListsOwners() {
        OwnerController controller = new OwnerController(new ClinicStore());
        Owner owner = new Owner(1L, "Sita", "9800000000", "sita@example.com");

        controller.addOwner(owner);

        assertEquals(1, controller.getOwners().size());
        assertEquals(owner, controller.getOwner(1L));
    }
}
