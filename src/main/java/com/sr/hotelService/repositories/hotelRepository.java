package com.sr.hotelService.repositories;


import com.sr.hotelService.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.*;

public interface hotelRepository  extends JpaRepository<Hotel, String> {
}
