package com.campus.cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.cms.model.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findByRoomNumber(String roomNumber);
}
