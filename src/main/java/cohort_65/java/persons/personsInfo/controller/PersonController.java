package cohort_65.java.persons.personsInfo.controller;

import cohort_65.java.persons.personsInfo.dto.AddPersonDto;
import cohort_65.java.persons.personsInfo.dto.CityPopulationDto;
import cohort_65.java.persons.personsInfo.dto.PersonDto;
import cohort_65.java.persons.personsInfo.dto.UpdateAddressDto;
import cohort_65.java.persons.personsInfo.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/person")
public class PersonController {

    private final PersonService personService;

    @PostMapping
    public boolean add(@RequestBody AddPersonDto dto) {
        personService.addNewPerson(dto);
        return true;
    }

    @GetMapping("/{id}")
    public PersonDto getById(@PathVariable Integer id) {
        return personService.getPersonById(id);
    }

    @GetMapping("/name/{name}")
    public List<PersonDto> getByName(@PathVariable String name) {
        return personService.getPersonsByName(name);
    }

    @GetMapping("/city/{city}")
    public List<PersonDto> getByCity(@PathVariable String city) {
        return personService.getPersonsByCity(city);
    }

    @GetMapping("/ages/{min}/{max}")
    public List<PersonDto> getByAges(@PathVariable int min, @PathVariable int max) {
        return personService.getPersonsByAges(min, max);
    }

    @PutMapping("/{id}/name/{newName}")
    public PersonDto updateName(@PathVariable Integer id, @PathVariable String newName) {
        return personService.updateNameById(id, newName);
    }

    @PutMapping("/{id}/address")
    public PersonDto updateAddress(@PathVariable Integer id, @RequestBody UpdateAddressDto updateAddressDto) {
        return personService.updateAddressById(id, updateAddressDto);
    }

    @DeleteMapping("/{id}")
    public PersonDto delete(@PathVariable Integer id) {
        return personService.removePersonById(id);
    }

    @GetMapping("/population/city")
    public List<CityPopulationDto> cityPopulation() {
        return personService.getCityPopulation();
    }
}