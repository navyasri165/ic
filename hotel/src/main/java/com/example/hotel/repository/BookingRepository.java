package com.example.hotel.repository;

import com.example.hotel.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByCustomerNameContainingIgnoreCase(String customerName);

    List<Booking> findByBookingStatusIgnoreCase(String bookingStatus);

    List<Booking> findByRoomNumber(String roomNumber);
}