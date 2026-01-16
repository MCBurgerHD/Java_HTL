package at.gv.bmbwf.personms.service;

import at.gv.bmbwf.personms.domain.Person;
import at.gv.bmbwf.personms.persistence.PersonRepository;
import at.gv.bmbwf.personms.presentation.Donation;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository personRepository;
    private final RestTemplate restTemplate;

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Optional<Person> findById(Long id) {
        return personRepository.findById(id);
    }

    @Transactional
    public Person save(Person person) {
        return personRepository.save(person);
    }

    public List<Donation> getDonations(Long personId) {
        ResponseEntity<Donation[]> result = restTemplate.getForEntity("http://localhost:8080/donation/api/donation/person/"+personId.toString(), Donation[].class);
        var donations = List.of(result.getBody());

        return donations;
    }
}