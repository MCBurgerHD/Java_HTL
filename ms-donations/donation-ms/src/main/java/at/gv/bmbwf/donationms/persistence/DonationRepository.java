package at.gv.bmbwf.donationms.persistence;


import at.gv.bmbwf.donationms.domain.Donation;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {
    List<Donation> findByPersonId(@NotNull Long personId);
}