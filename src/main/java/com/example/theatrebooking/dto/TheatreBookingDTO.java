package com.example.theatrebooking.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TheatreBookingDTO {
    private Integer bookingId;
    @NotBlank @Size(max = 100) private String customerName;
    @NotBlank @Size(max = 100) private String movieName;
    @NotNull private LocalDate showDate;
    @NotBlank @Pattern(regexp = "^(0?[1-9]|1[0-2]):[0-5][0-9]\s?(AM|PM)$", message = "Use time format such as 06:30 PM") private String showTime;
    @NotNull @Min(1) private Integer seatsBooked;
    @NotNull @DecimalMin("0.01") @Digits(integer = 8, fraction = 2) private BigDecimal unitPrice;
    private BigDecimal totalAmount;

    public Integer getBookingId() { return bookingId; }
    public void setBookingId(Integer bookingId) { this.bookingId = bookingId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }
    public LocalDate getShowDate() { return showDate; }
    public void setShowDate(LocalDate showDate) { this.showDate = showDate; }
    public String getShowTime() { return showTime; }
    public void setShowTime(String showTime) { this.showTime = showTime; }
    public Integer getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(Integer seatsBooked) { this.seatsBooked = seatsBooked; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
}
