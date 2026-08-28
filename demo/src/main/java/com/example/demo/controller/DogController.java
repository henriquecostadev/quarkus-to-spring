package com.example.demo.controller;

import com.example.demo.controller.mapper.DogRequestMapper;
import com.example.demo.controller.request.DogPostRequest;
import com.example.demo.model.Dog;
import com.example.demo.service.DogService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@RequestMapping("/dogs")
public class DogController {

    private final DogService dogService;
    private final DogRequestMapper dogRequestMapper;

    public DogController(DogService dogService, DogRequestMapper dogRequestMapper) {
        this.dogService = dogService;
        this.dogRequestMapper = dogRequestMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dog> getDog(@PathVariable Integer id) {

        Dog dog = dogService.findById(id);

        if (dog == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(dog);
    }

    @GetMapping
    public List<Dog> getDogs() {
        return dogService.findAll();
    }

    @PostMapping
    public ResponseEntity<String> createDog(@Valid @RequestBody DogPostRequest dogPostRequest) throws URISyntaxException {
        Dog dog = dogRequestMapper.toService(dogPostRequest);
        Integer id = dogService.create(dog);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("/{id}")
    public void removeDog(@PathVariable Integer id) {
        dogService.remove(id);
    }


    @PatchMapping
    public ResponseEntity<Dog> updateDog(@RequestBody Dog dog) {
        Dog returnDog = dogService.updateDog(dog);

        return ResponseEntity.ok(returnDog);
    }
}
