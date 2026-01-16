package dhondt;

import java.util.Map;
import java.util.Set;

public class SeatCalculator {

    /**
     * @param parties Parteien, welche für die Wahl registriert sind, darf nicht leer sein
     */
    public SeatCalculator(Set<String> parties) {
    }

    /**
     * Berechnet die Sitz-/Mandatsverteilung nach D'Hondt
     *
     * @param votesPerParty für jede Partei die Anzahl an abgegeben Stimmen für diese Partei, darf nicht leer sein
     * @param seats         Anzahl zu vergebender Sitze/Mandate, muss positiv sein
     * @return für jede Partei die Anzahl ihr zugeteilter Sitze/Mandate
     */
    public Map<String, Integer> calculate(Map<String, Long> votesPerParty, int seats) {
        return null;
    }
}
