package com.vetclinic.vet_clinic.service;

import com.vetclinic.vet_clinic.exception.NotFoundException;
import com.vetclinic.vet_clinic.model.Owner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClinicStoreTest {

    @Test
    void storesAndFindsAnOwner() {
        ClinicStore store = new ClinicStore();
        Owner owner = new Owner(1L, "Sita", "9800000000", "sita@example.com");

        store.saveOwner(owner);

        assertEquals(owner, store.getOwner(1L));
        assertEquals(1, store.getOwners().size());
    }

    @Test
    void throwsWhenAnOwnerDoesNotExist() {
        ClinicStore store = new ClinicStore();

        assertThrows(NotFoundException.class, () -> store.getOwner(1L));
    }
}
