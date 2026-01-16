import java.io.*;
import java.util.ArrayList;
import java.util.List;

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
    private String encryptSvn;
    private String encryptKennung;
    private static int key;

    private static final List<Character> reversed = getAlphabet("zyxwvutsrqponmlkjihgfedcba");

    public Schueler(String name, String vorname, String encryptSvn, String encryptKennung) {
        this.name = name;
        this.vorname = vorname;
        this.encryptSvn = encryptSvn;
        this.encryptKennung = encryptKennung;
    }


    public static List<Character> getAlphabet(String alphabet) {
        List<Character> list = new ArrayList<>();
        for (char ch : alphabet.toCharArray()) {
            list.add(ch);
        }
        return list;
    }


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

    public Schueler() {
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

    public static String decrypt(String str, int key) {
        return encrypt(str, -key);
    }

    public static String encrypt(String str, int key) {
        StringBuilder sb = new StringBuilder();
        String[] splited = str.split(" ");
        for (int i = 0; i < splited.length; i++) {
            String[] buchstaben = splited[i].split("");
            for (String splitBuchstabe : buchstaben) {
                char buchstabe = splitBuchstabe.charAt(0);

                if (buchstabe > 'a' && buchstabe < 'z') {
                    buchstabe = reversed.get((buchstabe-1+key) % reversed.size());
                }
                sb.append(buchstabe);
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    public void readObject(java.io.ObjectInputStream ois) throws IOException, ClassNotFoundException {
        name = ois.readUTF();
        vorname = ois.readUTF();
        kennung = Integer.parseInt(Schueler.decrypt(ois.readUTF(), this.key));
        sozialversicherungsnummer = Integer.parseInt(Schueler.decrypt(ois.readUTF(), this.key));
    }
    private static void writeObject(java.io.ObjectOutputStream oos, Schueler schueler) throws IOException, ClassNotFoundException {
        oos.writeObject(schueler);
    }


    public static void main(String[] args) {
        Schueler [] schuelers = new Schueler[5];
        schuelers[0] = new Schueler("Ertl", "Maximilian", encrypt(String.valueOf(5376300506L), 6),
                encrypt(String.valueOf(20200514), 6));
        schuelers[1] = new Schueler("Patru", "Elias", encrypt(String.valueOf(1234567891L), 6),
                encrypt(String.valueOf(20200515), 6));
        schuelers[2] = new Schueler("Mohnl", "Roman", encrypt(String.valueOf(1234567892L), 6),
                encrypt(String.valueOf(20200516), 6));
        schuelers[3] = new Schueler("Sprecher", "Tobias",encrypt(String.valueOf(1234567893L), 6),
                encrypt(String.valueOf(20200517),6));
        schuelers[4] = new Schueler("Otahal", "Tobias", encrypt(String.valueOf(1234567894L),6),
                encrypt(String.valueOf(20200518),6));

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("Serialisierung2/src/main/resources/schueler.txt")))  {
            for (Schueler schueler : schuelers) {
                writeObject(oos ,schueler);
            }
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        } catch (SecurityException se) {
            System.out.println("SecurityException : " + se);
        } catch (ClassNotFoundException cnfe) {
            System.out.println("Klasse nicht gefunden : " + cnfe);;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("Serialisierung2/src/main/resources/schueler.txt"))) {
            for (int i = 0; i < 5; i++) {
                Schueler schueler;
                schueler = (Schueler) ois.readObject();
                System.out.println(schueler.toString());
            }
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        } catch (SecurityException se) {
            System.out.println("SecurityException : " + se);
        } catch (ClassNotFoundException cnfe) {
            System.out.println("Klasse nicht gefunden : " + cnfe);;
        }

    }
}
