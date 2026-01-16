import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/**
 * Created: 09.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Main {

    static List<Player> playerList = new ArrayList<>();

    public static void readFromFile(String filename) {
        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
            String name;
            int yearLastMatch;
            int monthLastMatch;
            int dayLastMatch;
            int scorePerMinute;
            int wins;
            int losses;
            int offset = 1349;
            ra.seek(offset);
            while (ra.getFilePointer() != ra.length()) {
                name = ra.readUTF();
                ra.seek(ra.readUTF().length());
                yearLastMatch = ra.readInt();
                ra.seek(offset + 4);
                offset += 4;
                monthLastMatch = ra.readInt();
                ra.seek(offset + 4);
                offset += 4;
                dayLastMatch = ra.readInt();
                ra.seek(offset + 4);
                offset += 4;
                scorePerMinute = ra.readInt();
                ra.seek(offset + 4);
                offset += 4;
                wins = ra.readInt();
                ra.seek(offset + 4);
                offset += 4;
                losses = ra.readInt();
                ra.seek(offset + 4);
                offset += 4;
                playerList.add(new Player(name, yearLastMatch, monthLastMatch, dayLastMatch, scorePerMinute, wins, losses));
            }

        } catch (FileNotFoundException fnfe) {
            System.out.println("Datei nicht gefuden : " + fnfe);
        }catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }
    public static void findPlayer(String alias, int newScorePerMinute, int newWins, int newLosses) {
        try (RandomAccessFile ra = new RandomAccessFile("PathOfSurvival/src/main/resources/playerdata_new.bin", "rw")) {
            ra.seek(1349);
            long filePointer = 0;
            int readUtfLenght = 0;
            while (ra.readUTF().equals(alias)) {
                filePointer = ra.getFilePointer();
                readUtfLenght = ra.readUTF().length();
            }
            long skip = filePointer + readUtfLenght;
            ra.seek(skip);
            ra.writeInt(newScorePerMinute);
            skip += 4;
            ra.seek(skip);
            ra.writeInt(newWins);
            skip += 4;
            ra.seek(skip);
            ra.writeInt(newLosses);
            skip += 4;
            ra.seek(skip);
        } catch (FileNotFoundException fnfe) {
            System.out.println("Datei nicht gefuden : " + fnfe);
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }


    public static void main(String[] args) {
        readFromFile("PathOfSurvival/src/main/resources/playerdata_new.bin");
        for (Player player : playerList) {
            System.out.println(player.getAlias());
            System.out.println("--------------------------------------------");
            System.out.println("Score per Minute : " + player.getScorePerMinute());
            System.out.println("Wins : " + player.getWins());
            System.out.println("Losses : " + player.getLosses());
            System.out.println("--------------------------------------------");
        }
        findPlayer("HunterKiller11111elf", 15000, 1337, 0);
        findPlayer("CyberBob", 2, 1, 354);
        findPlayer("ShadowDeath42", 3, 0, 400);
    }

}
