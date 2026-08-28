package com.example.demo.controller;

import com.example.demo.controller.mapper.DogRequestMapper;
import com.example.demo.model.Dog;
import com.example.demo.service.DogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DogController.class)
class DogControllerTest {

    @Autowired
    MockMvc mockMvc;
//
//    @Autowired
//    ObjectMapper objectMapper;

    @MockitoBean
    DogService dogService;

    @MockitoBean
    DogRequestMapper dogRequestMapper;

    @Test
    void getDog_shouldReturn200andJsonDog_whenDogExists() throws Exception {
        Dog mockDog = new Dog();
        mockDog.setId(1);
        mockDog.setName("Luneta");

        Mockito.when(dogService.findById(Mockito.anyInt())).thenReturn(mockDog);

        mockMvc.perform(MockMvcRequestBuilders.get("/dogs/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Luneta"));
    }

    @Test
    void getDogs() throws Exception {
    }

    @Test
    void createDog_shouldReturn201withHeaderLocation_whenRequestIsValid() throws Exception {

        // configure mapper and service mocks used by the controller
        Dog mappedDog = new Dog();
        mappedDog.setName("Luneta");

        Mockito.when(dogRequestMapper.toService(Mockito.any())).thenReturn(mappedDog);
        Mockito.when(dogService.create(Mockito.any())).thenReturn(1);

        mockMvc.perform(MockMvcRequestBuilders.post("/dogs")
                        .contentType("application/json")
                        .content("{\"name\": \"Luneta\"}"))
                .andExpect(status().isCreated())
                // controller uses ServletUriComponentsBuilder.fromCurrentRequest + /{id}
                // MockMvc defaults host to http://localhost, so Location should be this
                .andExpect(header().string("Location", "http://localhost/dogs/1"));
    }

    @Test
    void createDog_shouldReturn400and_whenRequestIsInvalid() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/dogs")
                        .contentType("application/json")
                        .content("{\"name\": \"\"}")) // empty name is invalid
                .andExpect(status().isBadRequest());
    }

    @Test
    void removeDog() {
    }

    @Test
    void updateDog() {
    }
}