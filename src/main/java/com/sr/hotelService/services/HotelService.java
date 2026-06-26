package com.sr.hotelService.services;


import com.sr.hotelService.entities.Hotel;

import java.util.List;


public interface HotelService {

    Hotel create(Hotel hotel);

    List<Hotel> getAllHotel();

    Hotel getHotel(String hotelId);

    Hotel updateHotel(String hotelId, Hotel hotel);

    Hotel deleteHotel(String hotelId);
}
