package at.gv.bmbwf.donationms.service;


import at.gv.bmbwf.donationms.domain.Donation;
import at.gv.bmbwf.donationms.persistence.DonationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class DonationService {

    private final DonationRepository donationRepository;
    private final RestTemplate restTemplate;

    public List<Donation> findAll() {
        return donationRepository.findAll();
    }

    public List<Donation> findByPersonId(Long id) {
        return donationRepository.findByPersonId(id);
    }

    @Transactional
    public Donation save(Donation donation) {
        var result = restTemplate.getForObject("http://localhost:8080/person/api/persons/exist/"+donation.getPersonId(), Boolean.class);
        if (Boolean.FALSE.equals(result)) throw new NoSuchElementException("Person not found");
        return donationRepository.save(donation);
    }
}
