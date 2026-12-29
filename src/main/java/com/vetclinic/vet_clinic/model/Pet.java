package com.vetclinic.vet_clinic.model;

import java.time.LocalDate;

public class Pet {

    private Long id;
    private String name;
    private String species;
    private LocalDate dateOfBirth;
    private Long ownerId;

    public Pet() {
    }

    public Pet(Long id, String name, String species, LocalDate dateOfBirth, Long ownerId) {
        this.id = id;
        setName(name);
        this.species = species;
        setDateOfBirth(dateOfBirth);
        setOwnerId(ownerId);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pet name cannot be empty");
        }
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public final void setDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth is required");
        }
        if (dateOfBirth.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future");
        }
        this.dateOfBirth = dateOfBirth;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public final void setOwnerId(Long ownerId) {
        if (ownerId == null) {
            throw new IllegalArgumentException("Owner ID is required");
        }
        this.ownerId = ownerId;
    }
}
