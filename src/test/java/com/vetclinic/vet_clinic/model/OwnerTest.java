package com.vetclinic.vet_clinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OwnerTest {

    @Test
    void constructorStoresValues() {
        Owner owner = new Owner(1L, "Sita", "9800000000", "sita@example.com");

        assertEquals(1L, owner.getId());
        assertEquals("Sita", owner.getName());
        assertEquals("9800000000", owner.getPhone());
        assertEquals("sita@example.com", owner.getEmail());
    }

    @Test
    void constructorRejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Owner(1L, " ", "9800000000", "sita@example.com"));
    }

    @Test
    void setNameRejectsNull() {
        Owner owner = new Owner(1L, "Sita", "9800000000", "sita@example.com");

        assertThrows(IllegalArgumentException.class, () -> owner.setName(null));
    }
}
