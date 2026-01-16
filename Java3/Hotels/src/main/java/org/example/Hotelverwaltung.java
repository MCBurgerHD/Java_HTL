package org.example;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;

/**
 * Created: 23.02.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Hotelverwaltung {
    final String pfad = "src/main/resources/hotels2.db";
    int counter = 0;

    public void newDataFile(List<Hotel> hotels) {
        try (RandomAccessFile ra = new RandomAccessFile(pfad, "rw")) {
            ra.seek(0);
            for (int i = 0; i < hotels.size(); i++) {
                counter++;
                ra.write(i);
                ra.writeBoolean(true);
                ra.write(hotels.get(i).getName().getBytes());
                ra.write(hotels.get(i).getLocation().getBytes());
                ra.write(hotels.get(i).getSize());
                ra.writeBoolean(hotels.get(i).isSmoking());
                ra.write(hotels.get(i).getRate());
                ra.write(hotels.get(i).getOwner().getBytes());
            }
        }catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }

    public void appendHotel(Hotel hotel) {
        try (RandomAccessFile ra = new RandomAccessFile(pfad, "rw")) {
            ra.seek(ra.length());
            ra.write(counter);
            counter++;
            ra.writeBoolean(true);
            ra.write(hotel.getName().getBytes());
            ra.write(hotel.getLocation().getBytes());
            ra.write(hotel.getSize());
            ra.writeBoolean(hotel.isSmoking());
            ra.write(hotel.getRate());
            ra.write(hotel.getOwner().getBytes());
        }catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }
    public void insertHotel(Hotel hotel, int index) {
        try (RandomAccessFile ra = new RandomAccessFile(pfad, "rw")) {
            ra.seek(index);
            ra.write(counter);
            counter++;
            ra.writeBoolean(true);
            ra.write(hotel.getName().getBytes());
            ra.write(hotel.getLocation().getBytes());
            ra.write(hotel.getSize());
            ra.writeBoolean(hotel.isSmoking());
            ra.write(hotel.getRate());
            ra.write(hotel.getOwner().getBytes());
        }catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
    }
    public boolean setHotelValid(boolean gueltig, int index) {
        boolean valid = false;
        try (RandomAccessFile ra = new RandomAccessFile(pfad, "rw")) {
            ra.seek(index);
            ra.skipBytes(4);
            if (ra.readBoolean() != gueltig) {
                ra.writeBoolean(gueltig);
                valid = true;
            }
        }catch (IOException io) {
            System.out.println("Fehler : " + io);
        }
        return valid;
    }

    public Hotel changeHotelData(Hotel hotel, int index) {
        Hotel returnHotel = new Hotel();
        try (RandomAccessFile ra = new RandomAccessFile(pfad, "rw")) {
            ra.seek(index);
            returnHotel = new Hotel(ra.readInt(), ra.readBoolean(), ra.readLine(), ra.readLine(), ra.readInt(), ra.readBoolean(),
            ra.readInt(), ra.readLine());
            ra.write(counter);
            counter++;
            ra.writeBoolean(true);
            ra.write(hotel.getName().getBytes());
            ra.write(hotel.getLocation().getBytes());
            ra.write(hotel.getSize());
            ra.writeBoolean(hotel.isSmoking());
            ra.write(hotel.getRate());
            ra.write(hotel.getOwner().getBytes());
        }catch (IOException io) {
            System.out.println("Fehler : "+ io);
        }
        return returnHotel;
    }
}
