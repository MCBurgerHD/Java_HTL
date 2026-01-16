package org.example;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Created: 27.02.2023
 *
 * @author Maximilian Ertl (maxer)
 */
class HotelverwaltungTest {

    Hotel hotel = new Hotel(1, true, "Super Hotel", "Krems", 200, false, 8, "Schneider");
    Hotel hotel2 = new Hotel(2, false, "Star Hotel", "Saalbach", 300, true, 10, "Huber");
    String file = "src/main/resources/hotels2.db";

    @Test
    void newDataFile() throws IOException {
        Set<Hotel> hotelSet = Hotel.readHotels(file);
        List<Hotel> hotelList = new ArrayList<>(hotelSet);

        Hotelverwaltung hotelverwaltung = new Hotelverwaltung();
        hotelverwaltung.newDataFile(hotelList);
    }

    @Test
    void appendHotel() throws IOException {
        Set<Hotel> hotelSet = Hotel.readHotels(file);
        List<Hotel> hotelList = new ArrayList<>(hotelSet);

        Hotelverwaltung hotelverwaltung = new Hotelverwaltung();
        hotelverwaltung.appendHotel(hotel);
        hotelverwaltung.appendHotel(hotel2);
    }

    @Test
    void insertHotel() throws IOException {
        Set<Hotel> hotelSet = Hotel.readHotels(file);
        List<Hotel> hotelList = new ArrayList<>(hotelSet);

        Hotelverwaltung hotelverwaltung = new Hotelverwaltung();
        hotelverwaltung.insertHotel(hotel, 2);
        hotelverwaltung.insertHotel(hotel2, 4);
    }

    @Test
    void setHotelValid() throws IOException {
        Set<Hotel> hotelSet = Hotel.readHotels(file);
        List<Hotel> hotelList = new ArrayList<>(hotelSet);

        Hotelverwaltung hotelverwaltung = new Hotelverwaltung();
        hotelverwaltung.setHotelValid(true, 4);
    }

    @Test
    void changeHotelData() throws IOException {
        Set<Hotel> hotelSet = Hotel.readHotels(file);
        List<Hotel> hotelList = new ArrayList<>(hotelSet);

        Hotelverwaltung hotelverwaltung = new Hotelverwaltung();
        hotelverwaltung.newDataFile(hotelList);
        hotelverwaltung.insertHotel(hotel, 2);

        hotelverwaltung.changeHotelData(hotel2, 2);

    }
}