import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Created: 23.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Country implements Serializable {
    private String kurzzeichen;
    private String name;
    private String hauptstadt;
    private int flaeche;
    private int einwohnerZahl;


    public Country() {}

    public Country(String kurzzeichen, String name, String hauptstadt, int flaeche, int einwohnerZahl) {
        this.kurzzeichen = kurzzeichen;
        this.name = name;
        this.hauptstadt = hauptstadt;
        this.flaeche = flaeche;
        this.einwohnerZahl = einwohnerZahl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHauptstadt(String hauptstadt) {
        this.hauptstadt = hauptstadt;
    }

    public String getKurzzeichen() {
        return kurzzeichen;
    }

    public String getName() {
        return name;
    }

    public String getHauptstadt() {
        return hauptstadt;
    }

    public int getFlaeche() {
        return flaeche;
    }

    public int getEinwohnerZahl() {
        return einwohnerZahl;
    }

    public static List<Country> readFromFile(String filename) throws IOException {
        List<Country> countryList = new ArrayList<>();
       /* try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Country country;
            while (ois.read() != -1) {
                if (ois.readObject() instanceof Country) {
                    country = (Country) ois.readObject();
                    if (country.getKurzzeichen().length() != 2) {
                        System.out.println("Kurzzeichen nicht richtig!");
                    }
                    if (country.getFlaeche() <= 0) {
                        System.out.println("Flaeche UNGUELTIG!");
                    }
                    if (country.getEinwohnerZahl() <= 0) {
                        System.out.println("Einwohnerzahl UNGUELTIG!");
                    }
                    countryList.add((Country) ois.readObject());
            }
        }
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        } catch (ClassNotFoundException e) {
            System.out.println("Class not Found : " + e);
        }*/
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        String line;
        Country country;
        String [] splitted;
        br.readLine();
        while (br.readLine() != null) {
            line = br.readLine();
            splitted = line.split(";");
            country = new Country(splitted[0], splitted[1], splitted[2],
                    Integer.parseInt(splitted[3]), Integer.parseInt(splitted[4]));
            if (country.getKurzzeichen().length() != 2) {
                System.out.println("Kurzzeichen nicht richtig!");
            }
            if (country.getFlaeche() <= 0) {
                System.out.println("Flaeche UNGUELTIG!");
            }
            if (country.getEinwohnerZahl() <= 0) {
                System.out.println("Einwohnerzahl UNGUELTIG!");
            }
            countryList.add(country);
        }
        return countryList;
    }

    public void serialize(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }

    public void serializeUpperCase(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            Country ct = new Country(this.getKurzzeichen(), this.getName().toUpperCase(),
                    this.getHauptstadt().toUpperCase(), this.getFlaeche(), this.getEinwohnerZahl());
            oos.writeObject(ct);
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }

    @Override
    public String toString() {
        return this.getKurzzeichen() + " " + this.getName() + " " + this.getHauptstadt()
                + " " + this.getFlaeche() + " " + this.getEinwohnerZahl();
    }

    public static void main(String[] args) throws IOException {
        /*Country ct = new Country("JP", "Japan", "Tokio", 83482, 98914);
        ct.serialize("Serialisierung/src/main/resources/countries.csv");
        Country at = new Country("AT", "Austria", "Vienna", 838312, 90000);
        at.serializeUpperCase("Serialisierung/src/main/resources/countries.csv");*/
        List<Country> countryList = readFromFile("Serialisierung/src/main/resources/countries.csv");
        for (Country c : countryList) {
            System.out.println(c.toString());
        }
    }
}
