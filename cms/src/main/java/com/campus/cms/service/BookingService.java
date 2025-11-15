package com.campus.cms.service;

import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.campus.cms.model.Booking;
import com.campus.cms.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;

    public Booking createBooking(Booking booking) {
        
        LocalTime start = booking.getStartTime();
        LocalTime end = booking.getEndTime();

        if (start.isBefore(LocalTime.of(8, 15)) || end.isAfter(LocalTime.of(14, 55))) {
            throw new RuntimeException("Booking must be between 8:15 AM and 2:55 PM");
        }

        List<Booking> existing = bookingRepository.findByRoomNumberAndDate(booking.getRoomNumber(), booking.getDate());
        for (Booking b : existing) {
            if (!(end.isBefore(b.getStartTime()) || start.isAfter(b.getEndTime()))) {
                throw new RuntimeException("Room already booked for this slot");
            }
        }

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByTeacher(String teacherId) {
        return bookingRepository.findByTeacherId(teacherId);
    }

    public List<Booking> getBookingsByRoomAndDate(String roomNumber, java.time.LocalDate date) {
        return bookingRepository.findByRoomNumberAndDate(roomNumber, date);
    }

    public void cancelBooking(Long id) {
        bookingRepository.findById(id).ifPresent(b -> {
            b.setStatus(Booking.BookingStatus.CANCELLED);
            bookingRepository.save(b);
        });
    }
}
