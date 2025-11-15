package com.campus.cms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.campus.cms.model.Issue;
import com.campus.cms.model.IssueStatus;
import com.campus.cms.service.IssueService;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "*")
public class IssueController {
    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/room/{roomNumber}")
    public List<Issue> getIssuesByRoom(@PathVariable String roomNumber) {
        return issueService.getIssuesByRoom(roomNumber);
    }

    @PostMapping("/{roomId}")
    public Issue addIssue(@PathVariable Long roomId, @RequestBody Issue issue) {
        return issueService.addIssue(roomId, issue);
    }

    @PutMapping("/{id}")
    public Issue updateIssueStatus(
            @PathVariable Long id,
            @RequestParam IssueStatus status,
            @RequestParam(required = false) String comment,
            @RequestParam(required = false) String solvedBy) {
        return issueService.updateIssueStatus(id, status, comment, solvedBy);
    }
}
