package com.example.slotbooking.Service;

import com.example.slotbooking.Entity.Booking;
import com.example.slotbooking.Repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService{
@Autowired
private BookingRepository bookingRepository;
public Booking createBooking(Booking booking) { double total = booking.getNumberOfSlots() * booking.getPricePerSlot();
    booking.setTotalAmount(total);
    booking.setTotalAmount(booking.getNumberOfSlots() * booking.getPricePerSlot());


    booking.setStatus("CONFIRMED");

    return bookingRepository.save(booking); } }
