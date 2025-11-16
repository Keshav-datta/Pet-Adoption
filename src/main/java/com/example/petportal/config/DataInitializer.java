package com.example.petportal.config;

import com.example.petportal.model.Pet;
import com.example.petportal.service.PetService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final PetService petService;

    public DataInitializer(PetService petService) {
        this.petService = petService;
    }

    @Override
    public void run(String... args) {
        if (petService.listAll().isEmpty()) {
            Pet pet1 = new Pet();
            pet1.setName("Charlie");
            pet1.setBreed("Beagle");
            pet1.setSpecies("Dog");
            pet1.setAge("3 years");
            pet1.setGender("Male");
            pet1.setImageUrl("https://images.unsplash.com/photo-1544717297-fa95b6ee9643?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80");
            pet1.setDescription("Friendly and curious beagle who loves exploring and playing with toys. Great with children and other pets.");
            petService.save(pet1);

            Pet pet2 = new Pet();
            pet2.setName("Bella");
            pet2.setBreed("Maine Coon");
            pet2.setSpecies("Cat");
            pet2.setAge("2 years");
            pet2.setGender("Female");
            pet2.setImageUrl("https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80");
            pet2.setDescription("Gentle giant with a fluffy coat. Loves to cuddle and is very social with humans and other cats.");
            petService.save(pet2);

            Pet pet3 = new Pet();
            pet3.setName("Rocky");
            pet3.setBreed("Bulldog");
            pet3.setSpecies("Dog");
            pet3.setAge("4 years");
            pet3.setGender("Male");
            pet3.setImageUrl("https://images.unsplash.com/photo-1583337130417-3346a1be7dee?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80");
            pet3.setDescription("Calm and loyal companion. Perfect for apartment living and loves relaxing with his family.");
            petService.save(pet3);
        }
    }
}