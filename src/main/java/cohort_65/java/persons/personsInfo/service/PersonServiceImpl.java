package cohort_65.java.persons.personsInfo.service;


import cohort_65.java.persons.personsInfo.dao.PersonRepository;
import cohort_65.java.persons.personsInfo.dto.AddPersonDto;
import cohort_65.java.persons.personsInfo.dto.CityPopulationDto;
import cohort_65.java.persons.personsInfo.dto.PersonDto;
import cohort_65.java.persons.personsInfo.dto.UpdateAddressDto;
import cohort_65.java.persons.personsInfo.exception.NotFoundException;
import cohort_65.java.persons.personsInfo.model.Address;
import cohort_65.java.persons.personsInfo.model.Person;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    final PersonRepository personRepository;
    final ModelMapper modelMapper;
    final JdbcTemplate jdbcTemplate;

    @Override
    public PersonDto addNewPerson(AddPersonDto dto) {
        if (dto.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id is required");
        }
        if (personRepository.existsById(dto.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "id already exists");
        }
        Person saved = personRepository.save(modelMapper.map(dto, Person.class));
        return modelMapper.map(saved, PersonDto.class);

    }

    @Override
    public PersonDto getPersonById(Integer id) {
        Person person = personRepository.findById(id).orElseThrow(NotFoundException::new);
        return modelMapper.map(person, PersonDto.class);
    }

    @Override
    public List<PersonDto> getPersonsByName(String name) {
        return personRepository.findByName(name).stream()
                .map(p -> modelMapper.map(p, PersonDto.class))
                .toList();
    }

    @Override
    public List<PersonDto> getPersonsByCity(String city) {
        return personRepository.findByAddress_City(city).stream()
                .map(p -> modelMapper.map(p, PersonDto.class))
                .toList();
    }

    @Override
    public List<PersonDto> getPersonsByAges(int min, int max) {
        LocalDate today = LocalDate.now();
        LocalDate to = today.minusYears(min);
        LocalDate from = today.minusYears(max + 1).plusDays(1);
        return personRepository.findByBirthDateBetween(from, to).stream()
                .map(p -> modelMapper.map(p, PersonDto.class))
                .toList();
    }

    @Override
    public PersonDto updateNameById(Integer id, String newName) {
        Person person = personRepository.findById(id).orElseThrow(NotFoundException::new);
        person.setName(newName);
        return modelMapper.map(personRepository.save(person), PersonDto.class);
    }

    @Override
    public PersonDto updateAddressById(Integer id, UpdateAddressDto dto) {
        Person person = personRepository.findById(id).orElseThrow(NotFoundException::new);
        person.setAddress(modelMapper.map(dto, Address.class));
        return modelMapper.map(personRepository.save(person), PersonDto.class);
    }

    @Override
    public PersonDto removePersonById(Integer id) {
        Person person = personRepository.findById(id).orElseThrow(() -> new RuntimeException("Person not found"));
        personRepository.delete(person);
        return modelMapper.map(person, PersonDto.class);
    }

    @Override
    public List<CityPopulationDto> getCityPopulation() {
        String sql = "SELECT city AS city, COUNT(*) AS population FROM persons GROUP BY city ORDER BY city";
        return jdbcTemplate.query(sql, (rs, i) -> new CityPopulationDto(rs.getString("city"), rs.getInt("population")));
    }
}
