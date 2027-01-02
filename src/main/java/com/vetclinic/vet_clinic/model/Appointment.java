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
        if (petId == null) {
            throw new IllegalArgumentException("Pet ID is required");
        }
        this.petId = petId;
    }

    public Long getVetId() {
        return vetId;
    }

    public final void setVetId(Long vetId) {
        if (vetId == null) {
            throw new IllegalArgumentException("Vet ID is required");
        }
        this.vetId = vetId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public final void setDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Date and time is required");
        }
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
        if (status == null) {
            throw new IllegalArgumentException("Status is required");
        }
        this.status = status;
    }
}
