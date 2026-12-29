package com.vetclinic.vet_clinic.model;

import java.time.LocalDateTime;

public class Appointment {

    private Long id;
    private Long petId;
    private Long vetId;
    private LocalDateTime dateTime;
    private boolean emergency;
    private AppointmentStatus status;

    public Appointment() {
    }

    public Appointment(Long id, Long petId, Long vetId, LocalDateTime dateTime,
                       boolean emergency, AppointmentStatus status) {
        this.id = id;
        setPetId(petId);
        setVetId(vetId);
        setDateTime(dateTime);
        this.emergency = emergency;
        setStatus(status);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPetId() {
        return petId;
    }

    public final void setPetId(Long petId) {
        this.petId = petId;
    }

    public Long getVetId() {
        return vetId;
    }

    public final void setVetId(Long vetId) {
        this.vetId = vetId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public final void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public boolean isEmergency() {
        return emergency;
    }

    public void setEmergency(boolean emergency) {
        this.emergency = emergency;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public final void setStatus(AppointmentStatus status) {
        this.status = status;
    }
}
