package com.vetclinic.vet_clinic.service;

import com.vetclinic.vet_clinic.exception.NotFoundException;
import com.vetclinic.vet_clinic.model.Owner;
import com.vetclinic.vet_clinic.model.Appointment;
import com.vetclinic.vet_clinic.model.AppointmentStatus;
import com.vetclinic.vet_clinic.model.Pet;
import com.vetclinic.vet_clinic.model.Vet;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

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

    @Test
    void storesPetsAndVetsSeparately() {
        ClinicStore store = new ClinicStore();
        store.saveOwner(new Owner(null, "Sita", "9800000000", "sita@example.com"));
        Pet pet = new Pet(1L, "Bruno", "Dog", LocalDate.of(2020, 5, 1), 1L);
        Vet vet = new Vet(1L, "Dr Rai", "Surgery");

        store.savePet(pet);
        store.saveVet(vet);

        assertEquals(pet, store.getPet(1L));
        assertEquals(vet, store.getVet(1L));
    }

    @Test
    void storesAppointments() {
        ClinicStore store = new ClinicStore();
        Appointment appointment = new Appointment(1L, 2L, 3L,
                LocalDateTime.of(2027, 3, 1, 10, 0), false, AppointmentStatus.BOOKED);

        store.saveAppointment(appointment);

        assertEquals(appointment, store.getAppointment(1L));
    }

    @Test
    void deletesAnExistingOwner() {
        ClinicStore store = new ClinicStore();
        store.saveOwner(new Owner(1L, "Sita", "9800000000", "sita@example.com"));

        store.deleteOwner(1L);

        assertThrows(NotFoundException.class, () -> store.getOwner(1L));
    }

    @Test
    void deleteMethodsRejectMissingRecords() {
        ClinicStore store = new ClinicStore();

        assertThrows(NotFoundException.class, () -> store.deletePet(1L));
        assertThrows(NotFoundException.class, () -> store.deleteVet(1L));
        assertThrows(NotFoundException.class, () -> store.deleteAppointment(1L));
    }

    @Test
    void givesEachNewOwnerItsOwnId() {
        ClinicStore store = new ClinicStore();

        store.saveOwner(new Owner(null, "Sita", "9800000000", "sita@example.com"));
        store.saveOwner(new Owner(null, "Mina", "9811111111", "mina@example.com"));

        assertEquals("Sita", store.getOwner(1L).getName());
        assertEquals("Mina", store.getOwner(2L).getName());
    }

    @Test
    void updateRejectsAMissingOwner() {
        ClinicStore store = new ClinicStore();
        Owner owner = new Owner(null, "Sita", "9800000000", "sita@example.com");

        assertThrows(NotFoundException.class, () -> store.updateOwner(77L, owner));
        assertEquals(0, store.getOwners().size());
    }

    @Test
    void rejectsAPetWhoseOwnerDoesNotExist() {
        ClinicStore store = new ClinicStore();
        Pet pet = new Pet(null, "Bruno", "Dog", LocalDate.of(2020, 5, 1), 999L);

        assertThrows(NotFoundException.class, () -> store.savePet(pet));
        assertEquals(0, store.getPets().size());
    }
}
