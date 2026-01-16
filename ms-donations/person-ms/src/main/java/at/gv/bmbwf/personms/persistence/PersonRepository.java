package at.gv.bmbwf.personms.persistence;


import at.gv.bmbwf.personms.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}