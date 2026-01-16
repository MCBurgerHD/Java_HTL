package Buecher;

/**
 * Created: 22.12.2022
 *
 * @author Maximilian Ertl (maxer)
 */
public class Buch {
    private int id;
    private double preis;
    private String titel;
    private String autor;
    private int seiten;
    private int jahr;

    public Buch() {
    }
    public Buch(int id, String titel, String autor, double preis , int seiten, int jahr) {
        this.id = id;
        this.preis = preis;
        this.titel = titel;
        this.autor = autor;
        this.seiten = seiten;
        this.jahr = jahr;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPreis() {
        return preis;
    }

    public void setPreis(double preis) {
        this.preis = preis;
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getSeiten() {
        return seiten;
    }

    public void setSeiten(int seiten) {
        this.seiten = seiten;
    }

    public int getJahr() {
        return jahr;
    }

    public void setJahr(int jahr) {
        this.jahr = jahr;
    }

    public static Buch fromCSV(String info, char trenner) {
        String[] splited1 = info.split("\"");
        String[] splited2 = splited1[1].split(String.valueOf(trenner));

        return new Buch(1,splited1[0], splited2[0], Double.parseDouble(splited2[1]), Integer.parseInt(splited2[2]),
                Integer.parseInt(splited2[3]));
    }



}
