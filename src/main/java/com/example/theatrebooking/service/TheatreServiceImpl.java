package com.example.theatrebooking.service;

import com.example.theatrebooking.dto.TheatreBookingDTO;
import com.example.theatrebooking.entity.TheatreBooking;
import com.example.theatrebooking.exception.ResourceNotFoundException;
import com.example.theatrebooking.repository.TheatreRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;

@Service
public class TheatreServiceImpl implements TheatreService {
    private final TheatreRepository repository;
    public TheatreServiceImpl(TheatreRepository repository) { this.repository = repository; }

    private TheatreBooking toEntity(TheatreBookingDTO d, TheatreBooking e) {
        e.setCustomerName(d.getCustomerName().trim());
        e.setMovieName(d.getMovieName().trim());
        e.setShowDate(d.getShowDate());
        e.setShowTime(d.getShowTime().trim().toUpperCase());
        e.setSeatsBooked(d.getSeatsBooked());
        e.setUnitPrice(d.getUnitPrice());
        e.calculateTotal();
        return e;
    }
    private TheatreBookingDTO toDto(TheatreBooking e) {
        TheatreBookingDTO d = new TheatreBookingDTO();
        d.setBookingId(e.getBookingId()); d.setCustomerName(e.getCustomerName());
        d.setMovieName(e.getMovieName()); d.setShowDate(e.getShowDate());
        d.setShowTime(e.getShowTime()); d.setSeatsBooked(e.getSeatsBooked());
        d.setUnitPrice(e.getUnitPrice()); d.setTotalAmount(e.getTotalAmount());
        return d;
    }
    private List<TheatreBookingDTO> map(List<TheatreBooking> list) { return list.stream().map(this::toDto).toList(); }
    private TheatreBooking find(Integer id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + id)); }

    public TheatreBookingDTO addBooking(TheatreBookingDTO dto) { return toDto(repository.save(toEntity(dto, new TheatreBooking()))); }
    public List<TheatreBookingDTO> getAllBookings() { return map(repository.findAll()); }
    public TheatreBookingDTO getBookingById(Integer id) { return toDto(find(id)); }
    public TheatreBookingDTO updateBooking(Integer id, TheatreBookingDTO dto) { TheatreBooking e = find(id); toEntity(dto, e); return toDto(repository.save(e)); }
    public void cancelBooking(Integer id) { repository.delete(find(id)); }
    public List<TheatreBookingDTO> findByDate(LocalDate date) { return map(repository.findByShowDate(date)); }
    public List<TheatreBookingDTO> findByMovie(String movieName) { return map(repository.findByMovieNameIgnoreCase(movieName)); }
    public List<TheatreBookingDTO> findByCustomer(String customerName) { return map(repository.findByCustomerNameIgnoreCase(customerName)); }
}
