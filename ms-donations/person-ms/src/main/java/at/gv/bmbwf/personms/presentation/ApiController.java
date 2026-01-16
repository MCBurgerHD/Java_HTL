package at.gv.bmbwf.personms.presentation;


import at.gv.bmbwf.personms.domain.Address;
import at.gv.bmbwf.personms.domain.Person;
import at.gv.bmbwf.personms.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api")
public record ApiController(PersonService personService) {
    @GetMapping("/persons")
    public List<Person> getAllPersons() {
        return personService.findAll();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/persons")
    public Person createPerson(@Valid @RequestBody Person person) {
        return personService.save(person);
    }

    @GetMapping("/person/{id}")
    public PersonWithDonationsDTO getPersonById(@PathVariable Long id) {
        var person = personService.findById(id).orElseThrow();
        System.out.println(person);
        var donations = personService().getDonations(id);
        var personWithDonationsDTO = new PersonWithDonationsDTO(person, donations);
        return personWithDonationsDTO;
    }

    @PutMapping("/person/address/{id}")
    public Person changeAddress(@PathVariable Long id, @RequestBody AddressDTO addressDTO) {
        var person = personService.findById(id).orElseThrow();
        var newAddress = new Address(addressDTO.street(), addressDTO.city(), addressDTO.postalCode(), addressDTO.country());
        person.setAddress(newAddress);
        return personService.save(person);
    }

    @GetMapping("/persons/exist/{id}")
    public Boolean personExists(@PathVariable Long id) {
        var person = personService.findById(id);
        return person.isPresent();// keinen bock noch ein DTO nur für einen boolean zu machen tbh
    }
}