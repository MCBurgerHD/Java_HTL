package Schuelerverwaltung;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

/**
 * Created: 15.12.2022
 *
 * @author Maximilian Ertl (maxer)
 */
public class SchuelerVerwaltung {

    Collection<Schueler> schueler = new ArrayList<>();

    public SchuelerVerwaltung() {
    }

    public SchuelerVerwaltung(String path) throws IOException {
        try (Scanner scanner = new Scanner(new File(path))) {
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                try {
                    schueler.add(Schueler.makeSchueler(scanner.nextLine()));
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    public Set<Schueler> containsName(String name, boolean komplett) {
        Set<Schueler> nameSet = new TreeSet<>();
        for (Schueler schuelerName : schueler) {
            if (Objects.equals(schuelerName.getName(), name)) {
                nameSet.add(schuelerName);
            }
        }
        return nameSet;
    }

    public Set<Schueler> getAllWith(char geschlecht) {
        Set<Schueler> geschlechtSet = new TreeSet<>();

        for (Schueler schuelerGeschlecht : schueler) {
            if (schuelerGeschlecht.getGeschlecht() == geschlecht) {
                geschlechtSet.add(schuelerGeschlecht);
            }
        }
        return geschlechtSet;
    }

    public Set<Schueler> getGeborenBis(LocalDate datum, boolean vorNach) {
        Set<Schueler> geborenSet = new TreeSet<>();

        for (Schueler schulerGebroen : schueler) {
            if (vorNach) {
                if (schulerGebroen.getGeboren().compareTo(datum) < 1) {
                    geborenSet.add(schulerGebroen);
                }
            }
        }

        return geborenSet;
    }

    public Map<String, Integer> getKlassenAnzahl() {
        Map<String, Integer> klassenMap = new TreeMap<>();
        int anzahl = 0;

        for (Schueler klassenSchueler : schueler) {
            if (klassenMap.containsKey(klassenSchueler.getKlasse())) {
                anzahl = klassenMap.get(klassenSchueler.getKlasse());
                klassenMap.replace(klassenSchueler.getKlasse(), anzahl, anzahl + 1);
            }
            else {
                klassenMap.put(klassenSchueler.getKlasse(), 1);
            }
        }
        return klassenMap;
    }

    /*
    innerMapListe, innerMap sollte für jedes Geburtsdatum neu erzeugt werden
    */
    public Map<String, Map<String, List<String>>> getReligionsZugehoerigkeit() {
        Map<String, Map<String, List<String>>> religionMap = new TreeMap<>();
        Map<String, List<String>> innerMap = new TreeMap<>();
        List<String> innerMapList = new ArrayList<>();

        for (Schueler schuelerReligion : schueler) {
            if (religionMap.containsKey(schuelerReligion.getReligion())) {
                innerMapList.add(schuelerReligion.getName());
                innerMap.replace(schuelerReligion.getKlasse(), innerMapList);
                religionMap.replace(schuelerReligion.getReligion(), innerMap, innerMap);
            }
            else {
                innerMapList.add(schuelerReligion.getName());
                innerMap.put(schuelerReligion.getKlasse(), innerMapList);
                religionMap.put(schuelerReligion.getReligion(), innerMap);
            }
        }
        return religionMap;
    }

    public Map<LocalDate, Set<String>> getGeburtstagsListe() {
        Map<LocalDate, Set<String>> geburtstagsMap = new TreeMap<>();
        Set<String> geburtstagskinder = new TreeSet<>();

        for (Schueler schuelerGeburtstag : schueler) {
            if (geburtstagsMap.containsKey(schuelerGeburtstag.getGeboren())) {
                geburtstagskinder.add(schuelerGeburtstag.getName());
                geburtstagsMap.replace(schuelerGeburtstag.getGeboren(), geburtstagskinder, geburtstagskinder);
            }
            else {
                geburtstagskinder.add(schuelerGeburtstag.getName());
                geburtstagsMap.put(schuelerGeburtstag.getGeboren(), geburtstagskinder);
            }
        }
        return geburtstagsMap;
    }
    /*
    Set sollte für jedes Geburtsdatum neu erzeugt werden
    */

    public Map<LocalDate, Set<String>> getGeburtstagsListe(int jahr) {
        Map<LocalDate, Set<String>> geburtstagsMap = new TreeMap<>();
        Set<String> geburtstagskinder = new TreeSet<>();

        for (Schueler schuelerGeburtstag : schueler) {
            if (geburtstagsMap.containsKey(schuelerGeburtstag.getGeboren()) &&
                    schuelerGeburtstag.getGeboren().getYear() == jahr) {
                geburtstagskinder.add(schuelerGeburtstag.getName());
                geburtstagsMap.replace(schuelerGeburtstag.getGeboren(), geburtstagskinder, geburtstagskinder);
            }
            if (schuelerGeburtstag.getGeboren().getYear() == jahr) {
                geburtstagskinder.add(schuelerGeburtstag.getName());
                geburtstagsMap.put(schuelerGeburtstag.getGeboren(), geburtstagskinder);
            }
        }
        return geburtstagsMap;
    }

    public Set<Schueler> getSchuelerFromKlase(String klasse) {
        Set<Schueler> klasseSet = new TreeSet<>();
        for (Schueler schuelerKlasse : schueler) {
            if (Objects.equals(schuelerKlasse.getKlasse(), klasse)) {
                klasseSet.add(schuelerKlasse);
            }
        }
        return klasseSet;
    }
}
