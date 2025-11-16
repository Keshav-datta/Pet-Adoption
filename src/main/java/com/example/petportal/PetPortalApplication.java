package com.example.petportal;

import com.example.petportal.model.Pet;
import com.example.petportal.repository.PetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class PetPortalApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetPortalApplication.class, args);
    }

    // populate sample data if empty
    @Bean
    CommandLineRunner runner(PetRepository petRepository) {
        return args -> {
            if (petRepository.count() == 0) {
                Pet p1 = new Pet();
                p1.setName("Buddy");
                p1.setBreed("Golden Retriever");
                p1.setSpecies("Dog");
                p1.setAge("2 years");
                p1.setGender("Male");
                p1.setStatus("Available");
                p1.setImageUrl("https://via.placeholder.com/600x400?text=Buddy");
                p1.setDescription("Friendly golden retriever who loves people and walks.");
                p1.setDateAdded(new Date());
                petRepository.save(p1);

                Pet p2 = new Pet();
                p2.setName("Mittens");
                p2.setBreed("Indian Shorthair");
                p2.setSpecies("Cat");
                p2.setAge("1 year");
                p2.setGender("Female");
                p2.setStatus("Available");
                p2.setImageUrl("https://via.placeholder.com/600x400?text=Mittens");
                p2.setDescription("Calm lap cat, good with apartment living.");
                p2.setDateAdded(new Date());
                petRepository.save(p2);
            }
        };
    }
}
