package com.example.slotbooking.Controller;
import com.example.slotbooking.Entity.Booking;
import com.example.slotbooking.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired private BookingService bookingService;
    @PostMapping("/create")
    public Booking createBooking(@RequestBody Booking booking){
    return bookingService.createBooking(booking);
    }
}


