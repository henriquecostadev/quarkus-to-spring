package com.example.demo.controller.mapper;

import com.example.demo.controller.request.DogPostRequest;
import com.example.demo.model.Dog;
import org.springframework.stereotype.Component;

@Component
public class DogRequestMapper {

    public Dog toService(DogPostRequest dogPostRequest){
        Dog dog = new Dog();
        dog.setName(dogPostRequest.getName());
        return dog;
    }
}
