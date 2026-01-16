import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Created: 04.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class AsciiInputStream extends FileInputStream {
    String pfad;

    public AsciiInputStream(String pfad) throws FileNotFoundException {
        super(pfad);
    }

    public static String readLine(FileInputStream fis, FileOutputStream fos) {
        String str = "";
        try {
            while (fis.read() != '\n') {
            str = str + fis.read();
            }
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
        return str;
    }
}
