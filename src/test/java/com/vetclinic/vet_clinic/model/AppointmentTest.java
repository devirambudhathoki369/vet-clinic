package com.vetclinic.vet_clinic.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppointmentTest {

    @Test
    void constructorStoresValues() {
        LocalDateTime time = LocalDateTime.of(2027, 3, 1, 10, 0);
        Appointment appointment = new Appointment(1L, 2L, 3L, time, true, AppointmentStatus.BOOKED);

        assertEquals(1L, appointment.getId());
        assertEquals(2L, appointment.getPetId());
        assertEquals(3L, appointment.getVetId());
        assertEquals(time, appointment.getDateTime());
        assertTrue(appointment.isEmergency());
        assertEquals(AppointmentStatus.BOOKED, appointment.getStatus());
    }
}
