package dhondt;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class SeatCalculator {
    private Set<String> parteien;

    /**
     * @param parties Parteien, welche für die Wahl registriert sind, darf nicht leer sein
     */
    public SeatCalculator(Set<String> parties) {
        if (parties.isEmpty()) {
            throw new IllegalArgumentException("Es sethen keine Parteien zur Wahl!");
        }
        this.parteien = parties;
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
        if (seats <= 0) {
            throw new IllegalArgumentException("Sitze kleiner gleich 0!");
        }
        if (votesPerParty.isEmpty()) {
            throw new IllegalArgumentException("Keine Parteien mit Stimmen!");
        }

        for (Map.Entry<String, Long> entry : votesPerParty.entrySet()) {
            if(parteien.contains(entry.getKey())){
                map.put(entry.getKey(), 0);
            }
        }
        for (int i = 0; i < seats; i++) {
            double dividiert = 0;
            String partei = "";
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if ((votesPerParty.get(entry.getKey()) * 1.0 / (double) (entry.getValue() + 1)) > dividiert) {
                    dividiert = votesPerParty.get(entry.getKey()) * 1.0 / (double) (entry.getValue() + 1);
                    partei = entry.getKey();
                }
            }
            map.put(partei, map.get(partei)+1);
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 0) {
                map.remove(entry.getKey());
            }
        }
        return map;
    }
}
