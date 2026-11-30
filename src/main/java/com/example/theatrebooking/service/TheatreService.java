package com.example.theatrebooking.service;

import com.example.theatrebooking.dto.TheatreBookingDTO;
import java.time.LocalDate;
import java.util.List;

public interface TheatreService {
    TheatreBookingDTO addBooking(TheatreBookingDTO dto);
    List<TheatreBookingDTO> getAllBookings();
    TheatreBookingDTO getBookingById(Integer id);
    TheatreBookingDTO updateBooking(Integer id, TheatreBookingDTO dto);
    void cancelBooking(Integer id);
    List<TheatreBookingDTO> findByDate(LocalDate date);
    List<TheatreBookingDTO> findByMovie(String movieName);
    List<TheatreBookingDTO> findByCustomer(String customerName);
}
