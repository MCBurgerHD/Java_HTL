package Schuelerverwaltung;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 * Created: 01.12.2022
 *
 * @author Maximilian Ertl (maxer)
 */
public class Schueler implements Comparable <Schueler> {
    private String klasse;
    private String name;
    private String vorname;
    private char geschlecht;
    private LocalDate geboren;
    private String religion;


    List<Schueler> schuelerListe = new ArrayList<>();

    public Schueler() {
        this("xXHIF", "Mustermann", "Max", 'D', LocalDate.parse("2000-01-01"),
                "-");
    }

    public Schueler(String klasse, String name, String vorname, char geschlecht, LocalDate geboren, String religion) {
        this.klasse = klasse;
        this.name = name;
        this.vorname = vorname;
        this.geschlecht = geschlecht;
        this.geboren = geboren;
        this.religion = religion;
    }

    public String getKlasse() {
        return klasse;
    }

    public String getName() {
        return name;
    }

    public String getVorname() {
        return vorname;
    }

    public char getGeschlecht() {
        return geschlecht;
    }

    public LocalDate getGeboren() {
        return geboren;
    }

    public String getReligion() {
        return religion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Schueler schueler = (Schueler) o;
        return Objects.equals(klasse, schueler.klasse) && Objects.equals(name, schueler.name) && Objects.equals(vorname, schueler.vorname) && Objects.equals(geboren, schueler.geboren);
    }

    @Override
    public int hashCode() {
        return Objects.hash(klasse, name, vorname, geboren);
    }

    public List<Schueler> readFromFile(String path) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(path))) {
            String line;
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                line = scanner.nextLine();
                String[] splited = line.split(";");
                DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                Schueler schueler = new Schueler(splited[0], splited[1], splited[2], splited[3].charAt(0),
                    LocalDate.parse(splited[4], formater), splited[5]);
                schuelerListe.add(schueler);
            }
        }
        catch (FileNotFoundException f) {
            System.out.println("404 File not found!");
        }
        return schuelerListe;
    }

    public static Schueler makeSchueler(String line) {
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

        if (line == null) {
            throw new IllegalArgumentException("Line ist NULL!");
        }
        String [] splited = line.split(";");
        if (splited.length < 6) {
            throw new IllegalArgumentException("Line enthaelt nich alle benoetigten Werte!");
        }
        return new Schueler(splited[0], splited[1], splited[2], splited[3].charAt(0),
            LocalDate.parse(splited[4], formater), splited[5]);
    }

    public int getAge(LocalDate date) {
        int age = 0;

        if (date == null) {
            throw new IllegalArgumentException("Datum ist NULL!");
        }
        if (date.getYear() < getGeboren().getYear()) {
            throw new IllegalArgumentException("Student not born yet");
        }
        age = date.getYear() - getGeboren().getYear();
        if (date.getMonthValue() > getGeboren().getMonthValue()) {
            age--;
        }
        if (date.getDayOfMonth() > getGeboren().getDayOfMonth()){
            age--;
        }
        if (age < 0) {
            throw new IllegalArgumentException("Schueler noch nicht geboren!" + date.toString());
        }
        return age;
    }

    @Override
    public int compareTo(Schueler o) {
        int rueckgabe = 0;
        rueckgabe = this.klasse.compareTo(o.klasse);
        if (rueckgabe == 0) {
            rueckgabe = this.name.compareTo(o.name);
        }
        if (rueckgabe == 0) {
            rueckgabe = this.vorname.compareTo(o.vorname);
        }
        if (rueckgabe == 0) {
            rueckgabe = this.geboren.compareTo(o.geboren);
        }
        return rueckgabe;
    }

    public static void main(String[] args) throws FileNotFoundException {
        Schueler schueler = new Schueler("3AHIF", "Ertl", "Maximilian", 'M',
                LocalDate.parse("2006-05-30"), "röm.-kath.");
        List<Schueler> liste;
        liste = schueler.readFromFile("resources\\Schuelerverwaltung\\Schueler_SortName.csv");
        for (int i = 0; i < liste.size(); i++) {
            System.out.println(liste.get(i));
        }
    }


}
