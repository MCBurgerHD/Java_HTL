package RandomAccess;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.*;

/**
 * Created: 26.01.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Numbers {

    public static void createFile(String filename, List<Integer> values) throws IOException {
        try (RandomAccessFile ra = new RandomAccessFile(new File(filename),"rw")) {
            if (values.get(0) == 0) {
                ra.writeDouble(values.get(0));
                for (double integer : values) {
                    ra.writeDouble(integer);
                }
            }
            if (values.get(0) == 1) {
                ra.writeDouble(values.get(0));
                for (double doubl : values) {
                    ra.writeDouble(doubl);
                }
            }

        }
    }

    public static List<Number> getContents(String filename) throws IOException {
        List<Number> list = new ArrayList<>();
        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
        for (int i = 0; i < ra.length(); i++) {
            if (ra.readByte() != 1 || ra.read() != 0) {
                throw new IllegalArgumentException("Falsche Struktur!");
            }
            byte byt = ra.readByte();
            ra.seek(1);
            if (byt == 0 && ra.readDouble() != ra.readByte()) {
                throw new IllegalArgumentException("Falsche Folge!");
            }
            if (byt == 1 && ra.readInt() != ra.readByte()) {
                throw new IllegalArgumentException("Falsche Folge!");
            }
            else {
                for (int j = 0; j < ra.length() - 4; j++) {
                    list.add(ra.read());
                    ra.seek(j);
                }
            }
        }
    }
        return list;
    }

    public static Map<String, Set<Number>> groupByType(List<? extends Number> numbers) {
        Map<String, Set<Number>> map = new TreeMap<>();
        Set<Number> set = new TreeSet<>();

        for (int i = 0; i < numbers.size(); i++) {
            if (map.containsKey(numbers.get(i).getClass())) {
                set.add(numbers.get(i));
                map.replace(numbers.get(i).getClass().toString(), set);
            }
            else {
                set.add(numbers.get(i));
                map.put(numbers.get(i).getClass().toString(), set);
            }
        }
        return map;
    }
}
