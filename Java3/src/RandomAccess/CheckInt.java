package RandomAccess;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * Created: 26.01.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class CheckInt {
    public static void createFile(String filename, double... values) throws IOException {
        if (isValidFile(filename)) {
            throw new IOException("Datei Ungueltig!");
        }
        try (RandomAccessFile ra = new RandomAccessFile(new File(filename),"rw")) {
            ra.setLength(0);
            ra.write(values.length);
            for (double doubl : values) {
                ra.writeDouble(doubl);
            }
        }
    }

    public static boolean isValidFile(String filename) throws IOException {
        if (filename == null) {
            throw new IOException("Dateiname Ungueltig!");
        }
        try (RandomAccessFile ra = new RandomAccessFile(new File(filename),"r")) {
            int laenge = ra.readInt();
            return (ra.length() - 4) / 8 == laenge;
        }
    }

    public static String getFileInfo(String filename) throws IOException {
        String fileInfo = "";

        if (isValidFile(filename)) {
            throw new IOException("Datei Ungueltig!");
        }
        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
        int kontrollInt = ra.readInt();
            System.out.println("Saved Values : " + kontrollInt);
        ra.seek(4);
        for (int i = 0; i < ra.length(); i++) {
            System.out.print(ra.readDouble() + "\\");
            ra.seek(8);
        }
    }
        return fileInfo;
    }

    public static void append(String filename, double toAppend) throws IOException {
        if (isValidFile(filename)) {
            throw new IOException("Datei Ungueltig!");
        }
        try (RandomAccessFile ra = new RandomAccessFile(filename, "rw")) {
            int laenge = ra.readInt();
            ra.seek(0);
            ra.writeInt(++laenge);
            ra.seek(ra.length());
            ra.writeDouble(toAppend);
        }
    }
}
