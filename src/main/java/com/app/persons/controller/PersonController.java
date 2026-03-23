package com.app.persons.controller;

import com.app.persons.entity.Person;
import com.app.persons.repository.PersonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Person> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Person create(@RequestBody Person person) {
        return repository.save(person);
    }

    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.findByCityOfLivingIgnoreCase(city);
    }

    @GetMapping("/by-age")
    public List<Person> getByAge(@RequestParam int age) {
        return repository.findByAgeLessThanOrderByAgeAsc(age);
    }

    @GetMapping("/by-name-surname")
    public Optional<Person> getByNameSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return repository.findByNameAndSurname(name, surname);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}