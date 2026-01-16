import java.io.*;

/**
 * Created: 30.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Schueler implements Serializable{
    private String name;
    private String vorname;
    private long sozialversicherungsnummer;
    private int kennung;


    public boolean svnTester(long svn) {
        if (String.valueOf(svn).length() != 10) {
            return false;
        }
        int prefix = (int) (svn / 100000);
        if (prefix < 0 || prefix > 99999) {
            System.out.println("Ersten fünf Zahlen sind ungültig!");
            return false;
        }
        int suffix = (int) (svn % 100000);
        if (suffix < 1 || suffix > 99999) {
            System.out.println("Letzten fünf Zahlen sind ungültig!");
            return false;
        }
        else {
            return true;
        }
    }

    public boolean kennungTester(int kennung) {
        if (kennung < 0) {
            System.out.println("Kennung Negativ!");
            return false;
        }
        if (String.valueOf(kennung).length() != 8) {
            System.out.println("Länge der Kennung ungültig!");
            return false;
        }
        else {
            return true;
        }
    }

    public Schueler(String name, String vorname, long sozialversicherungsnummer, int kennung) {
        this.name = name;
        this.vorname = vorname;
        if (svnTester(sozialversicherungsnummer)) {
            this.sozialversicherungsnummer = sozialversicherungsnummer;
        }
        if (kennungTester(kennung)) {
            this.kennung = kennung;
        }
    }

    public void serialize(String filename) {
        try {
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
            fos.close();
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }

    public static Schueler deserialize(String filename) {
        Schueler schueler = null;
        try {
            FileInputStream fis = new FileInputStream(filename);
            ObjectInputStream ois = new ObjectInputStream(fis);
            schueler = (Schueler) ois.readObject();
            ois.close();
            fis.close();
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        } catch (ClassNotFoundException e) {
            System.out.println("Klasse nicht gefunden : " + e);
        }
        return schueler;
    }

    public String getName() {
        return name;
    }

    public String getVorname() {
        return vorname;
    }

    public long getSozialversicherungsnummer() {
        return sozialversicherungsnummer;
    }

    public int getKennung() {
        return kennung;
    }

    @Override
    public String toString() {
        return getName() + " " + getVorname() + " " + getSozialversicherungsnummer() + " " + getKennung();
    }

    public String caeserVerschluesselung(String text, int verschiebung ) {
        String str = "";

        for (int i = 0; i < text.length(); i++) {
            char chr = text.charAt(i);

            if (Character.isLetter(chr)) {
                chr = (char) (((int) chr + verschiebung - 97) % 26 + 97);
            }

            str = String.valueOf(chr);
        }

        return str;
    }

    public String caeserEntschluesselung(String text, int verschiebung) {
        String str = "";

        for (int i = 0; i < text.length(); i++) {
            char chr = text.charAt(i);

            if (Character.isLetter(chr)) {
                chr = (char) (((int) chr - verschiebung - 97 + 26) % 26 + 97);
            }

            str = String.valueOf(chr);
        }
        return str;
    }


    public static void main(String[] args) {
        Schueler [] schuelers = new Schueler[5];
        schuelers[0] = new Schueler("Ertl", "Maximilian", 5376300506L, 20200514);
        schuelers[1] = new Schueler("Patru", "Elias", 1234567891L, 20200515);
        schuelers[2] = new Schueler("Mohnl", "Roman", 1234567892L, 20200516);
        schuelers[3] = new Schueler("Sprecher", "Tobias",1234567893L, 20200517);
        schuelers[4] = new Schueler("Otahal", "Tobias", 1234567894L, 20200518);

        for (int i = 0; i < schuelers.length; i++) {
            schuelers[i].serialize("Serialisierung2/src/main/resources/schueler.txt");
        }
        System.out.println(deserialize("Serialisierung2/src/main/resources/schueler.txt").toString());
    }
}
