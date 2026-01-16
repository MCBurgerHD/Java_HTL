package dhondt;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class SeatCalculator {
    private Set<String> partei;

    /**
     * @param parties Parteien, welche für die Wahl registriert sind, darf nicht leer sein
     */
    public SeatCalculator(Set<String> parties) {
        if (parties.size() == 0) {
            throw new IllegalArgumentException("Es sethen keine Parteien zur Wahl!");
        }
        this.partei = parties;
    }

    /**
     * Berechnet die Sitz-/Mandatsverteilung nach D'Hondt
     *
     * @param votesPerParty für jede Partei die Anzahl an abgegeben Stimmen für diese Partei, darf nicht leer sein
     * @param seats         Anzahl zu vergebender Sitze/Mandate, muss positiv sein
     * @return für jede Partei die Anzahl ihr zugeteilter Sitze/Mandate
     */
    public Map<String, Integer> calculate(Map<String, Long> votesPerParty, int seats) {
        Map<String, Integer> map = new TreeMap<>();
        for (Map.Entry<String, Long> entry : votesPerParty.entrySet()) {
            if (entry.getValue() == 0) {
                throw new IllegalArgumentException("Keine Stimmen vorhanden!");
            }
        }
        if (seats <= 0) {
            throw new IllegalArgumentException("Sitze kleiner gleich 0!");
        }
        if (votesPerParty.size() == 0) {
            throw new IllegalArgumentException("Keine Parteien mit Stimmen!");
        }
        if (votesPerParty.size() == 1) {
            /*for (Map.Entry<String, Long> entry : votesPerParty.entrySet()) {
                map.put(entry.getKey(), seats);
            }*/
            throw new IllegalArgumentException("Nur eine Partei vorhanden!");
        }
        else {
            for (Map.Entry<String, Long> entry : votesPerParty.entrySet()) {
                map.put(entry.getKey(), 1);
            }

            for (Map.Entry<String, Long> entry : votesPerParty.entrySet()) {
                map.put(entry.getKey(), (int) (entry.getValue() / (seats + 1)));
            }
        }
        return map;
    }
}
