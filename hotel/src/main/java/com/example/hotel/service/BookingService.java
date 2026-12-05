
package com.example.hotel.service;

import com.example.hotel.dao.BookingDAO;
import com.example.hotel.entity.Booking;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingDAO bookingDAO;

    public BookingService(BookingDAO bookingDAO) {
        this.bookingDAO = bookingDAO;
    }

    // Create booking
    public Booking createBooking(Booking booking) {

        validateDates(booking);

        if (booking.getBookingStatus() == null) {
            booking.setBookingStatus("CONFIRMED");
        }

        return bookingDAO.save(booking);
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingDAO.findAll();
    }

    // Get booking by ID
    public Booking getBookingById(int id) {

        return bookingDAO.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Booking not found with ID: " + id));
    }

    // Update booking
    public Booking updateBooking(int id, Booking booking) {

        Booking existing = getBookingById(id);

        validateDates(booking);

        existing.setCustomerName(booking.getCustomerName());
        existing.setPhoneNumber(booking.getPhoneNumber());
        existing.setRoomNumber(booking.getRoomNumber());
        existing.setRoomType(booking.getRoomType());
        existing.setCheckinDate(booking.getCheckinDate());
        existing.setCheckoutDate(booking.getCheckoutDate());
        existing.setNumberOfGuests(booking.getNumberOfGuests());
        existing.setBookingStatus(booking.getBookingStatus());

        return bookingDAO.update(existing);
    }

    // Delete booking
    public void deleteBooking(int id) {

        getBookingById(id);
        bookingDAO.deleteById(id);
    }

    // Cancel booking
    public Booking cancelBooking(int id) {

        Booking booking = getBookingById(id);

        booking.setBookingStatus("CANCELLED");

        return bookingDAO.update(booking);
    }

    // Search by customer
    public List<Booking> searchByCustomer(String name) {
        return bookingDAO.findByCustomerName(name);
    }

    // Search by status
    public List<Booking> searchByStatus(String status) {
        return bookingDAO.findByStatus(status);
    }

    // Search by room number
    public List<Booking> searchByRoom(String roomNumber) {
        return bookingDAO.findByRoomNumber(roomNumber);
    }

    // Validate check-in and check-out dates
    private void validateDates(Booking booking) {

        if (booking.getCheckinDate() == null ||
            booking.getCheckoutDate() == null) {

            throw new IllegalArgumentException(
                "Check-in and check-out dates are required"
            );
        }

        if (!booking.getCheckoutDate()
                .isAfter(booking.getCheckinDate())) {

            throw new IllegalArgumentException(
                "Check-out date must be after check-in date"
            );
        }
    }
}
