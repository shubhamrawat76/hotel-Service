package com.sr.hotelService.services.Impl;

import com.sr.hotelService.entities.Hotel;
import com.sr.hotelService.exceptions.NotFoundException;
import com.sr.hotelService.repositories.hotelRepository;
import com.sr.hotelService.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {


    @Autowired
    private hotelRepository hotelRepository;


    @Override
    public Hotel create(Hotel hotel) {
        String randomHotelId = UUID.randomUUID().toString();
        hotel.setHotelId(randomHotelId);
        return  hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotel() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotel(String hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(()->new NotFoundException("hotel Not Found "+hotelId));

        return hotel;
    }

    @Override
    public Hotel updateHotel(String hotelId, Hotel hotel) {
        Hotel updatedhotel = hotelRepository.findById(hotelId).orElseThrow(()->new NotFoundException("hotel Not Found "+hotelId));
        updatedhotel.setHotelName(hotel.getHotelName());
        updatedhotel.setAbout(hotel.getAbout());
        updatedhotel.setLocation(hotel.getLocation());
        return hotelRepository.save(updatedhotel);
    }

    @Override
    public Hotel deleteHotel(String hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(()->new NotFoundException("hotel Not Found "+hotelId));
         hotelRepository.delete(hotel);

        return hotel;
    }
}
