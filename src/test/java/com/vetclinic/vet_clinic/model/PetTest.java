package com.vetclinic.vet_clinic.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PetTest {

    private static final LocalDate BORN = LocalDate.of(2020, 5, 1);

    @Test
    void constructorStoresValues() {
        Pet pet = new Pet(1L, "Bruno", "Dog", BORN, 2L);

        assertEquals(1L, pet.getId());
        assertEquals("Bruno", pet.getName());
        assertEquals("Dog", pet.getSpecies());
        assertEquals(BORN, pet.getDateOfBirth());
        assertEquals(2L, pet.getOwnerId());
    }

    @Test
    void constructorRejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Pet(1L, " ", "Dog", BORN, 2L));
    }

    @Test
    void constructorRejectsFutureDateOfBirth() {
        LocalDate future = LocalDate.now().plusDays(2);

        assertThrows(IllegalArgumentException.class, () -> new Pet(1L, "Bruno", "Dog", future, 2L));
    }

    @Test
    void constructorRejectsMissingOwner() {
        assertThrows(IllegalArgumentException.class, () -> new Pet(1L, "Bruno", "Dog", BORN, null));
    }
}
