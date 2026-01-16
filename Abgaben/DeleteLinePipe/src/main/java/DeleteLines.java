import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Created: 02.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class DeleteLines {
    public static void main(String[] args) {
        try {
            FileOutputStream fos = new FileOutputStream("DeleteLinePipe/src/main/resources/output.txt");
            FileInputStream fis = new FileInputStream("DeleteLinePipe/src/main/resources/input.txt");
            fos.write(AsciiInputStream.readLine(fis, fos).getBytes());
            fis.close();
            fos.close();
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }
}
