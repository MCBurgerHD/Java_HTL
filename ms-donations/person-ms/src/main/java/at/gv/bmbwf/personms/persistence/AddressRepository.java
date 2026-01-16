package at.gv.bmbwf.personms.persistence;

import at.gv.bmbwf.personms.domain.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}