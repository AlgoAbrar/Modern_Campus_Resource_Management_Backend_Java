package com.campus.cms.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.cms.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByRoomNumberAndDate(String roomNumber, LocalDate date);

    List<Booking> findByTeacherId(String teacherId);
}
