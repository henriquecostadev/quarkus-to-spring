package com.example.demo.service;

import com.example.demo.model.Dog;
import com.example.demo.repository.DogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DogService {

    private final DogRepository dogRepository;

    public DogService(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }


    public Integer create(Dog dog) {
        return dogRepository.add(dog);
    }

    public void remove(Integer id) {
        dogRepository.remove(id);
    }

    public Dog findById(Integer id) {
        return dogRepository.findById(id);
    }

    public List<Dog> findAll() {
        return dogRepository.findAll();
    }

    public Dog updateDog(Dog dogInput) {
        Dog dog = dogRepository.findById(dogInput.getId());

        if (dog == null) {
            throw new RuntimeException("Dog id " + dogInput.getId() + " not found");
        }

        dog.setName(dogInput.getName());

        return dogRepository.update(dog);
    }

}
