package com.vetclinic.vet_clinic.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void constructorRejectsMissingValues() {
        LocalDateTime time = LocalDateTime.of(2027, 3, 1, 10, 0);

        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(1L, null, 3L, time, false, AppointmentStatus.BOOKED));
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(1L, 2L, null, time, false, AppointmentStatus.BOOKED));
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(1L, 2L, 3L, null, false, AppointmentStatus.BOOKED));
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(1L, 2L, 3L, time, false, null));
    }
}
