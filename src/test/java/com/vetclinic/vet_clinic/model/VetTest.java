package com.vetclinic.vet_clinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VetTest {

    @Test
    void constructorStoresValues() {
        Vet vet = new Vet(1L, "Dr Rai", "Surgery");

        assertEquals(1L, vet.getId());
        assertEquals("Dr Rai", vet.getName());
        assertEquals("Surgery", vet.getSpecialisation());
    }

    @Test
    void constructorRejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Vet(1L, " ", "Surgery"));
    }

    @Test
    void setSpecialisationRejectsNull() {
        Vet vet = new Vet(1L, "Dr Rai", "Surgery");

        assertThrows(IllegalArgumentException.class, () -> vet.setSpecialisation(null));
    }
}
