import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

/**
 * Created: 02.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Pipe extends StreamCopier{
    public static void main(String[] args) {
        try {
        PipedOutputStream pos = new PipedOutputStream();
        PipedInputStream pis = new PipedInputStream(pos);
        copyByte(System.in, pos);
        FileOutputStream fos = new FileOutputStream("DeleteLinePipe/src/main/resources/PipeOutput.txt");
        copyBuffered(pis, fos, 4);
        pos.close();
        pis.close();
        fos.close();
        } catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }
}
