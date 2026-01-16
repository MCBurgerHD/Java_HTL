package at.gv.bmbwf.donationms.presentation;


import at.gv.bmbwf.donationms.domain.Donation;
import at.gv.bmbwf.donationms.service.DonationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api")
public record ApiController(DonationService donationService) {

    @GetMapping("/donations")
    public List<Donation> getAllDonations() {
        return donationService.findAll();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/donations")
    public Donation createDonation(@Valid @RequestBody Donation donation) {
        return donationService.save(donation);
    }

    @GetMapping("/donation/person/{id}")
    public List<Donation> getDonation(@PathVariable Long id) {
        var donationsForPerson = donationService.findByPersonId(id);
        if(donationsForPerson.isEmpty()) throw new NoSuchElementException("donation not found");
        return donationsForPerson;
    }
}