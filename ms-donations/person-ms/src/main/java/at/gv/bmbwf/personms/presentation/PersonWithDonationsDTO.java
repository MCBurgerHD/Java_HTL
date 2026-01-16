package at.gv.bmbwf.personms.presentation;

import at.gv.bmbwf.personms.domain.Person;

import java.util.List;

public record PersonWithDonationsDTO (Person person, List<Donation> donations) {
}
