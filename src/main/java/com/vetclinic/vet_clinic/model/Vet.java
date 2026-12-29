package com.vetclinic.vet_clinic.model;

public class Vet {

    private Long id;
    private String name;
    private String specialisation;

    public Vet() {
    }

    public Vet(Long id, String name, String specialisation) {
        this.id = id;
        setName(name);
        setSpecialisation(specialisation);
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
            throw new IllegalArgumentException("Vet name cannot be empty");
        }
        this.name = name;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public final void setSpecialisation(String specialisation) {
        if (specialisation == null || specialisation.isBlank()) {
            throw new IllegalArgumentException("Vet specialisation cannot be empty");
        }
        this.specialisation = specialisation;
    }
}
