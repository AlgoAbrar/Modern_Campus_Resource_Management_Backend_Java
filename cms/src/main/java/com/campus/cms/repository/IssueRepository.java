package com.campus.cms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.cms.model.Issue;
import com.campus.cms.model.Room;

public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByRoom(Room room);
}
