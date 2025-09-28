package cohort_65.java.persons.personsInfo.service;

import cohort_65.java.persons.personsInfo.dto.AddPersonDto;
import cohort_65.java.persons.personsInfo.dto.CityPopulationDto;
import cohort_65.java.persons.personsInfo.dto.PersonDto;
import cohort_65.java.persons.personsInfo.dto.UpdateAddressDto;

import java.util.List;

public interface PersonService {
    PersonDto addNewPerson(AddPersonDto addPersonDto);
    PersonDto getPersonById(Integer id);
    List<PersonDto> getPersonsByName(String name);
    List<PersonDto> getPersonsByCity(String city);
    List<PersonDto> getPersonsByAges(int min, int max);
    PersonDto updateNameById(Integer id, String newName);
    PersonDto updateAddressById(Integer id, UpdateAddressDto addressDto);
    PersonDto removePersonById(Integer id);
    List<CityPopulationDto> getCityPopulation();
}
