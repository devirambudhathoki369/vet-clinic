package com.vetclinic.vet_clinic.model;

public class Owner {

    private Long id;
    private String name;
    private String phone;
    private String email;

    public Owner() {
    }

    public Owner(Long id, String name, String phone, String email) {
        this.id = id;
        setName(name);
        this.phone = phone;
        this.email = email;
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
            throw new IllegalArgumentException("Owner name cannot be empty");
        }
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
