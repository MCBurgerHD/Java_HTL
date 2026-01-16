package at.gv.bmbwf.personms.presentation;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Donation(Long id, Long personId, LocalDate depositDate, BigDecimal amount) {
}
