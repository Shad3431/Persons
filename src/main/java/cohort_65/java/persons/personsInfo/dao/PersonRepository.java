package cohort_65.java.persons.personsInfo.dao;

import cohort_65.java.persons.personsInfo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Integer> {
    List<Person> findByName(String name);

    List<Person> findByAddress_City(String city);


    List<Person> findByBirthDateBetween(LocalDate from, LocalDate to);

}
