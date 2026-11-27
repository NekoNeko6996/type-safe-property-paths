package com.example.type_safe_property_paths;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

import org.springframework.data.core.PropertyPath;
import org.springframework.data.domain.Sort;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;

@Component
@RequiredArgsConstructor  
public class DataLoader implements CommandLineRunner {

    private final PersonRepository repository;
    private final JdbcAggregateTemplate template;

    @Override
    public void run(String... args) throws Exception {
        
        repository.saveAll(
            List.of(
                new Person(null, "Dan", "Vega", "Cleveland", "US"),
                new Person(null, "DaShaun", "Carter", "Kansas City", "US"),
                new Person(null, "Josh", "Long", "San Francisco", "US"),
                new Person(null, "Cora", "Iberkleid", "New York City", "US"),
                new Person(null, "Michael", "Cote", "Amsterdamn", "NL")
            )
        );

        // OLD SORT
        // simpleSortOldWay();

        // NEW SORT
        simpleSortNewWay();
    }

    public void simpleSortOldWay() {
        // OLD
        List<Person> oldSort = repository.findAll(Sort.by("lastname")); // <- typo PropertyReferenceException at runtime
        
        // OLD WORK
        // List<Person> oldSort = repository.findAll(Sort.by("lastName"));

        oldSort.forEach(System.out::print); 
    }

    public void simpleSortNewWay() {
        // NEW
        List<Person> oldSort = repository.findAll(Sort.by(Person::getLastName)); // <- 

        oldSort.forEach(System.out::println); 
    }

    public void newCriteriaTemplate() {
        List<Person> oldCriteria = template.findAll(
            Query.query(Criteria.where(Person::getLastName).is("Vega")),
            Person.class
        );

        oldCriteria.forEach(System.out::println);
    }

    public void compositeOld() {
        List<Person> oldCriteria = template.findAll(
            Query.query(Criteria.where("address.country").is("us")),
            Person.class
        );

        oldCriteria.forEach(System.out::println);
    }

    public void compositeNew() {
        List<Person> oldCriteria = template.findAll(
            Query.query(Criteria.where(PropertyPath.of(Person::getAddress).then(Address::getCountry)).is("us")),
            Person.class
        );

        oldCriteria.forEach(System.out::println);
    }
}
