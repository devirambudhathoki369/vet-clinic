package com.vetclinic.vet_clinic.controller;

import com.vetclinic.vet_clinic.exception.NotFoundException;
import com.vetclinic.vet_clinic.service.ClinicStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OwnerController.class)
class OwnerControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClinicStore clinicStore;

    @Test
    void missingOwnerReturns404WithMessage() throws Exception {
        when(clinicStore.getOwner(99L)).thenThrow(new NotFoundException("Owner not found: 99"));

        mockMvc.perform(get("/owners/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Owner not found: 99"));
    }

    @Test
    void blankNameReturns400AndSavesNothing() throws Exception {
        mockMvc.perform(post("/owners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \" \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Owner name cannot be empty"));

        verify(clinicStore, never()).saveOwner(any());
    }
}
