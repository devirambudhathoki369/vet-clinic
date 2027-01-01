package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.model.Appointment;
import com.vetclinic.vet_clinic.model.AppointmentStatus;
import com.vetclinic.vet_clinic.service.ClinicStore;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppointmentControllerTest {

    @Test
    void createsAndFindsAnAppointment() {
        AppointmentController controller = new AppointmentController(new ClinicStore());
        Appointment appointment = new Appointment(1L, 2L, 3L,
                LocalDateTime.of(2027, 3, 1, 10, 0), true, AppointmentStatus.BOOKED);

        controller.addAppointment(appointment);

        assertEquals(appointment, controller.getAppointment(1L));
    }
}
