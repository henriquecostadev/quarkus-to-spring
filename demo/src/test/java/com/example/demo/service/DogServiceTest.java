package com.example.demo.service;

import com.example.demo.model.Dog;
import com.example.demo.repository.DogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class DogServiceTest {

    @InjectMocks
    DogService dogService;

    @Mock
    DogRepository dogRepository;

//    @BeforeEach
//    void resetMocks() {
//        Mockito.reset(dogRepository);
//    }

    @Test
    void create() {
        Mockito.when(dogRepository.add(Mockito.any())).thenReturn(1);
        Integer id = dogService.create(new Dog());
        assertEquals(1, id);
        Mockito.verify(dogRepository, Mockito.times(1)).add(Mockito.any());
    }

    @Test
    void remove() {
        assertDoesNotThrow(() -> dogService.remove(1));
        Mockito.verify(dogRepository, Mockito.times(1)).remove(Mockito.anyInt());
    }

    @Test
    void shouldUpdateDog() {
        Dog dog = new Dog();
        dog.setId(1);

        Mockito.when(dogRepository.findById(dog.getId())).thenReturn(new Dog());
        Mockito.when(dogRepository.update(Mockito.any())).thenReturn(new Dog());


        assertNotNull(dogService.updateDog(dog));

        Mockito.verify(dogRepository, Mockito.times(1)).findById(Mockito.anyInt());
        Mockito.verify(dogRepository, Mockito.times(1)).update(Mockito.any());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentDog() {
        Dog dog = new Dog();
        dog.setId(1);

        Mockito.when(dogRepository.findById(dog.getId())).thenReturn(null);

        assertThrows(RuntimeException.class, () -> dogService.updateDog(dog));

        Mockito.verify(dogRepository, Mockito.times(1)).findById(Mockito.anyInt());
    }

}
