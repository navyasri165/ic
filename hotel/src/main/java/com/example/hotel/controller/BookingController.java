
package com.example.hotel.controller;

import com.example.hotel.entity.Booking;
import com.example.hotel.service.BookingService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5500",
    "http://localhost:5173"
})

public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // 1. Create new booking
    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    // 2. Get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // 3. Get booking by ID
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable int id) {
        return bookingService.getBookingById(id);
    }

    // 4. Update booking
    @PutMapping("/{id}")
    public Booking updateBooking(
            @PathVariable int id,
            @RequestBody Booking booking) {

        return bookingService.updateBooking(id, booking);
    }

    // 5. Delete booking
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable int id) {

        bookingService.deleteBooking(id);

        return "Booking deleted successfully!";
    }

    // 6. Cancel booking
    @PutMapping("/{id}/cancel")
    public Booking cancelBooking(@PathVariable int id) {
        return bookingService.cancelBooking(id);
    }

    // 7. Search bookings by customer name
    @GetMapping("/customer/{name}")
    public List<Booking> searchByCustomer(@PathVariable String name) {
        return bookingService.searchByCustomer(name);
    }

    // 8. Search bookings by status
    @GetMapping("/status/{status}")
    public List<Booking> searchByStatus(@PathVariable String status) {
        return bookingService.searchByStatus(status);
    }

    // 9. Search bookings by room number
    @GetMapping("/room/{roomNumber}")
    public List<Booking> searchByRoom(
            @PathVariable String roomNumber) {

        return bookingService.searchByRoom(roomNumber);
    }
}
