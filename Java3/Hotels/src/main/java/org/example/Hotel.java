package org.example;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.time.LocalDate;
import java.util.*;

/**
 * Created: 16.02.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Hotel implements Comparable<Hotel> {
    private int id;
    private boolean valid;
    private String name;
    private String location;
    private int size;
    private boolean smoking;
    private int rate;
    private LocalDate date;
    private String owner;

    public Hotel() {}

    public Hotel(String name, String location, int size, boolean smoking,
                 int rate, LocalDate date, String owner) {
        this.name = name;
        this.location = location;
        this.size = size;
        this.smoking = smoking;
        this.rate = rate;
        this.date = date;
        this.owner = owner;
    }

    public Hotel(int id, boolean valid, String name, String location, int size, boolean smoking,
                 int rate, String owner) {
        this.id = id;
        this.valid = valid;
        this.name = name;
        this.location = location;
        this.size = size;
        this.smoking = smoking;
        this.rate = rate;
        this.owner = owner;
    }
    // noch machen
    public Hotel(byte[] data, Map<String, Short> columns) {
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getSize() {
        return size;
    }

    public boolean isSmoking() {
        return smoking;
    }

    public int getRate() {
        return rate;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getOwner() {
        return owner;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setSmoking(boolean smoking) {
        this.smoking = smoking;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public static Set<Hotel> readHotels(String filename) throws IOException {
        if (filename.equals("") || filename == null) {
            throw new IllegalArgumentException("Filemane Ungueltig!");
        }
        Set<Hotel> hotelSet = new TreeSet<>();
        Map<String, Short> colMap = new TreeMap<>();
        String name;
        short groesse;
        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
            ra.seek(getStartingOffset(filename));
            for (int i = 0; i < ra.readShort() /*Coloumns Länge*/; i++) {
                short laengeVonName = ra.readShort();
                byte[] nameInBytes = new byte[laengeVonName];
                ra.read(nameInBytes);
                name = new String(nameInBytes);
                groesse = ra.readShort();
                colMap.put(name, groesse);
            }
            byte[] bytes = new byte[0];
            while (ra.getFilePointer() < ra.length()) {
                if (ra.readShort() != 0x0000 && ra.readShort() != 0x8000) {
                    throw new IllegalArgumentException("Hotel ist Ungueltig!");
                }
                if (ra.readShort() == 0x8000) {
                    throw new IllegalArgumentException("Hotel ist GELOESCHT!");
                }
                Map<String, String> hotelMitInfos = new TreeMap<>();
                for (Map.Entry<String, Short> entry : colMap.entrySet()) {
                    bytes = new byte[entry.getValue()];
                    ra.read(bytes);
                    hotelMitInfos.put(entry.getKey(), new String(bytes));
                }
                Hotel hotel = new Hotel(bytes, colMap);
                if (ra.readShort() == 0x0000) {
                    hotelSet.add(hotel);
                }
            }
        }catch (FileNotFoundException f) {
            System.out.println("File not found : " + f);
        }
        return hotelSet;
    }

    public static int getStartingOffset(String filename) throws IOException {
        if (filename.equals("") || filename == null) {
            throw new IllegalArgumentException("Filemane Ungueltig!");
        }
        int offset = 0;
        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
            ra.seek(4);
            offset = ra.readInt();
        }
        return offset;
    }

    public static Map<String, Short> readColumns(String filename) throws IOException {
        if (filename.equals("") || filename == null) {
            throw new IllegalArgumentException("Filemane Ungueltig!");
        }
        Map<String, Short> colMap = new LinkedHashMap<>();
        String name;
        short groesse;
        try (RandomAccessFile ra = new RandomAccessFile(filename, "r")) {
            ra.seek(8);

            short columns = ra.readShort();
            for (int i = 0; i < columns; i++) {
                short laengeVonName = ra.readShort();
                byte[] nameInBytes = new byte[laengeVonName];
                ra.read(nameInBytes);
                name = new String(nameInBytes);
                groesse = ra.readShort();
                colMap.put(name, groesse);
            }
        }catch (FileNotFoundException f) {
            System.out.println("File Not Found : " + f);
        }
        return colMap;
    }

    @Override
    public int compareTo(Hotel o) {
        int result = location.compareTo(o.location);
        if (result != 0) {
            return result;
        }
        return name.compareTo(o.name);
    }
}