package dev.gaurav.springreactivedemo.repository;

import dev.gaurav.springreactivedemo.domain.Person;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class PersonRepositoryImpl implements PersonRepository {

    Person testPerson1 = Person.builder().firstName("Test").lastName("User1").build();
    Person testPerson2 = Person.builder().firstName("Test").lastName("User2").build();
    Person testPerson3 = Person.builder().firstName("Test").lastName("User3").build();
    Person testPerson4 = Person.builder().firstName("Test").lastName("User4").build();

    @Override
    public Mono<Person> getById(Integer id) {
        return Mono.just(testPerson1);
    }

    @Override
    public Flux<Person> getAll() {
        return Flux.just(testPerson1, testPerson2, testPerson3, testPerson4);
    }
}
