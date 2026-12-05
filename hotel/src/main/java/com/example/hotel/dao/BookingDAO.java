
package com.example.hotel.dao;

import com.example.hotel.entity.Booking;
import com.example.hotel.repository.BookingRepository;

import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class BookingDAO {

    private final BookingRepository bookingRepository;

    public BookingDAO(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Create booking
    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Get all bookings
    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    public Optional<Booking> findById(int id) {
        return bookingRepository.findById(id);
    }

    // Update booking
    public Booking update(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Delete booking
    public void deleteById(int id) {
        bookingRepository.deleteById(id);
    }

    // Search by customer name
    public List<Booking> findByCustomerName(String name) {
        return bookingRepository
                .findByCustomerNameContainingIgnoreCase(name);
    }

    // Search by booking status
    public List<Booking> findByStatus(String status) {
        return bookingRepository
                .findByBookingStatusIgnoreCase(status);
    }

    // Search by room number
    public List<Booking> findByRoomNumber(String roomNumber) {
        return bookingRepository.findByRoomNumber(roomNumber);
    }
}
