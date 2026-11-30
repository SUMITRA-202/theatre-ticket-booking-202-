package com.example.theatrebooking.controller;

import com.example.theatrebooking.dto.TheatreBookingDTO;
import com.example.theatrebooking.service.TheatreService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/theatre-bookings")
@CrossOrigin
public class TheatreController {
    private final TheatreService service;
    public TheatreController(TheatreService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<TheatreBookingDTO> add(@Valid @RequestBody TheatreBookingDTO dto) {
        TheatreBookingDTO saved = service.addBooking(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getBookingId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
    @GetMapping public ResponseEntity<List<TheatreBookingDTO>> all() { return ResponseEntity.ok(service.getAllBookings()); }
    @GetMapping("/{id}") public ResponseEntity<TheatreBookingDTO> byId(@PathVariable Integer id) { return ResponseEntity.ok(service.getBookingById(id)); }
    @PutMapping("/{id}") public ResponseEntity<TheatreBookingDTO> update(@PathVariable Integer id, @Valid @RequestBody TheatreBookingDTO dto) { return ResponseEntity.ok(service.updateBooking(id, dto)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Integer id) { service.cancelBooking(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/reports/date")
    public ResponseEntity<List<TheatreBookingDTO>> byDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate showDate) { return ResponseEntity.ok(service.findByDate(showDate)); }
    @GetMapping("/reports/movie") public ResponseEntity<List<TheatreBookingDTO>> byMovie(@RequestParam String movieName) { return ResponseEntity.ok(service.findByMovie(movieName)); }
    @GetMapping("/reports/customer") public ResponseEntity<List<TheatreBookingDTO>> byCustomer(@RequestParam String customerName) { return ResponseEntity.ok(service.findByCustomer(customerName)); }
}
