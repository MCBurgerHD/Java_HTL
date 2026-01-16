package org.example;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Created: 02.02.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class RandomAccessFileII {

    public void createFile(String filename) throws IOException {
        List<String> liste = new ArrayList<>();

        try (RandomAccessFile datei = new RandomAccessFile(filename, "r")) {
            while (datei.getFilePointer() != datei.length()) {
                liste.add(datei.readLine());
            }


        } catch (IOException e) {
            System.out.println("File Not Found :" + e);
        }

        try (RandomAccessFile ra = new RandomAccessFile("file.txt" , "rw")) {
            ra.setLength(0);
            try{
                for (String s : liste) {
                    int integer = Integer.parseInt(s);
                    ra.writeChar('i');
                    ra.writeInt(integer);
                }
                } catch (NumberFormatException n) {
                try {


                    for (String s : liste) {
                        double doubl = Double.parseDouble(s);
                        ra.writeChar('d');
                        ra.writeDouble(doubl);
                    }
                }
                catch (NumberFormatException n2) {
                    for (String s : liste) {
                        if (s.equals("true")) {
                            ra.writeChar('t');
                        }
                        if (s.equals("false")) {
                            ra.writeChar('f');
                        }
                    }
                }
            }
        }
    }

    public Map<String, List<? extends Object>> readBin(String filename) throws FileNotFoundException {
        Map<String, List<? extends Object>> map = new TreeMap<>();
        List<Integer> listInt = new ArrayList<>();
        List<Double> listDouble = new ArrayList<>();
        List<Boolean> listBoolean = new ArrayList<>();

        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
            for (int i = 0; i < ra.length(); i++) {
                try {
                    int integer = Integer.parseInt(String.valueOf(ra.read()));
                    listInt.add(integer);
                }catch (NumberFormatException n) {
                    try {
                        double doubl = Double.parseDouble(String.valueOf(ra.read()));
                        listDouble.add(doubl);
                    }catch (NumberFormatException n2) {
                        boolean bool = Boolean.parseBoolean(String.valueOf(ra.read()));
                        listBoolean.add(bool);
                    }
                }
            }
            map.put("Integer", listInt);
            map.put("Double", listDouble);
            map.put("Boolean", listBoolean);

        }
        catch (IOException f) {
            System.out.println("File Not Found : " + f);
        }
        return map;
    }

    public static void main(String[] args) throws IOException {
        RandomAccessFileII randomAccessFileII = new RandomAccessFileII();

        randomAccessFileII.createFile("RandomAccessFileII/src/main/resources/test.txt");
        randomAccessFileII.readBin("file.txt");
        //System.out.println(randomAccessFileII.readBin("file.txt"));
    }
}
