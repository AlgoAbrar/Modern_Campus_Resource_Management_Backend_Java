package com.campus.cms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.campus.cms.model.Issue;
import com.campus.cms.model.IssueStatus;
import com.campus.cms.model.Room;
import com.campus.cms.repository.IssueRepository;
import com.campus.cms.repository.RoomRepository;

@Service
public class IssueService {
    private final IssueRepository issueRepository;
    private final RoomRepository roomRepository;

    public IssueService(IssueRepository issueRepository, RoomRepository roomRepository) {
        this.issueRepository = issueRepository;
        this.roomRepository = roomRepository;
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    public List<Issue> getIssuesByRoom(String roomNumber) {
        Room room = roomRepository.findByRoomNumber(roomNumber);
        return issueRepository.findByRoom(room);
    }

    public Issue addIssue(Long roomId, Issue issue) {
        Room room = roomRepository.findById(roomId).orElseThrow();
        issue.setRoom(room);
        return issueRepository.save(issue);
    }

    public Issue updateIssueStatus(Long id, IssueStatus status, String comment, String solvedBy) {
        Issue issue = issueRepository.findById(id).orElseThrow();
        issue.setStatus(status);
        issue.setComment(comment);
        issue.setSolvedBy(solvedBy);
        return issueRepository.save(issue);
    }
}
