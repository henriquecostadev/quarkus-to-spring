package com.example.demo.repository;

import com.example.demo.model.Dog;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class DogRepository {
    List<Dog> dogs = new ArrayList<>();
    AtomicInteger id = new AtomicInteger();

    public List<Dog> findAll(){
        return dogs;
    }

    public Dog findById(Integer id){

        return dogs.stream().filter(dog -> dog.getId().equals(id)).findFirst().orElse(null);

    }

    public Integer add(Dog dog){
        dog.setId(id.addAndGet(1));
        dogs.add(dog);
        return dog.getId();
    }

    public void remove(Integer id){
        dogs.removeIf(dog -> dog.getId().equals(id));
    }

    public Dog update(Dog dog){
        Dog updatedDog = dogs.stream().filter(d -> d.getId().equals(dog.getId())).findFirst().get();
        updatedDog.setName(dog.getName());
        return updatedDog;
    }
}

