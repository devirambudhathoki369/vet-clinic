package com.vetclinic.vet_clinic.service;

import com.vetclinic.vet_clinic.exception.NotFoundException;
import com.vetclinic.vet_clinic.model.Appointment;
import com.vetclinic.vet_clinic.model.Owner;
import com.vetclinic.vet_clinic.model.Pet;
import com.vetclinic.vet_clinic.model.Vet;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClinicStore {

    private final Map<Long, Owner> owners = new LinkedHashMap<>();
    private final Map<Long, Pet> pets = new LinkedHashMap<>();
    private final Map<Long, Vet> vets = new LinkedHashMap<>();
    private final Map<Long, Appointment> appointments = new LinkedHashMap<>();

    private long nextOwnerId = 1;
    private long nextPetId = 1;
    private long nextVetId = 1;
    private long nextAppointmentId = 1;

    public List<Owner> getOwners() {
        return new ArrayList<>(owners.values());
    }

    public Owner getOwner(Long id) {
        Owner owner = owners.get(id);
        if (owner == null) {
            throw new NotFoundException("Owner not found: " + id);
        }
        return owner;
    }

    public Owner saveOwner(Owner owner) {
        owner.setId(nextOwnerId++);
        owners.put(owner.getId(), owner);
        return owner;
    }

    public Owner updateOwner(Long id, Owner owner) {
        getOwner(id);
        owner.setId(id);
        owners.put(id, owner);
        return owner;
    }

    public void deleteOwner(Long id) {
        getOwner(id);
        owners.remove(id);
    }

    public List<Pet> getPets() {
        return new ArrayList<>(pets.values());
    }

    public Pet getPet(Long id) {
        Pet pet = pets.get(id);
        if (pet == null) {
            throw new NotFoundException("Pet not found: " + id);
        }
        return pet;
    }

    public Pet savePet(Pet pet) {
        getOwner(pet.getOwnerId());
        pet.setId(nextPetId++);
        pets.put(pet.getId(), pet);
        return pet;
    }

    public Pet updatePet(Long id, Pet pet) {
        getPet(id);
        getOwner(pet.getOwnerId());
        pet.setId(id);
        pets.put(id, pet);
        return pet;
    }

    public void deletePet(Long id) {
        getPet(id);
        pets.remove(id);
    }

    public List<Vet> getVets() {
        return new ArrayList<>(vets.values());
    }

    public Vet getVet(Long id) {
        Vet vet = vets.get(id);
        if (vet == null) {
            throw new NotFoundException("Vet not found: " + id);
        }
        return vet;
    }

    public Vet saveVet(Vet vet) {
        vet.setId(nextVetId++);
        vets.put(vet.getId(), vet);
        return vet;
    }

    public Vet updateVet(Long id, Vet vet) {
        getVet(id);
        vet.setId(id);
        vets.put(id, vet);
        return vet;
    }

    public void deleteVet(Long id) {
        getVet(id);
        vets.remove(id);
    }

    public List<Appointment> getAppointments() {
        return new ArrayList<>(appointments.values());
    }

    public Appointment getAppointment(Long id) {
        Appointment appointment = appointments.get(id);
        if (appointment == null) {
            throw new NotFoundException("Appointment not found: " + id);
        }
        return appointment;
    }

    public Appointment saveAppointment(Appointment appointment) {
        appointment.setId(nextAppointmentId++);
        appointments.put(appointment.getId(), appointment);
        return appointment;
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {
        getAppointment(id);
        appointment.setId(id);
        appointments.put(id, appointment);
        return appointment;
    }

    public void deleteAppointment(Long id) {
        getAppointment(id);
        appointments.remove(id);
    }
}
