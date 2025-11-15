package com.campus.cms.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.campus.cms.model.Booking;
import com.campus.cms.service.BookingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        return ResponseEntity.ok(bookingService.createBooking(booking));
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<Booking>> getTeacherBookings(@PathVariable String teacherId) {
        return ResponseEntity.ok(bookingService.getBookingsByTeacher(teacherId));
    }

    @GetMapping("/room/{roomNumber}")
    public ResponseEntity<List<Booking>> getRoomBookings(
            @PathVariable String roomNumber,
            @RequestParam LocalDate date) {
        return ResponseEntity.ok(bookingService.getBookingsByRoomAndDate(roomNumber, date));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.ok("Booking cancelled");
    }
}
