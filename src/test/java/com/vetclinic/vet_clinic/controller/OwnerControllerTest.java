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

    @Test
    void updatesAndDeletesAnOwner() {
        OwnerController controller = new OwnerController(new ClinicStore());
        controller.addOwner(new Owner(1L, "Sita", "9800000000", "sita@example.com"));

        Owner changed = new Owner(99L, "Mina", "9811111111", "mina@example.com");
        controller.updateOwner(1L, changed);

        assertEquals("Mina", controller.getOwner(1L).getName());
        controller.deleteOwner(1L);
        assertEquals(0, controller.getOwners().size());
    }
}
