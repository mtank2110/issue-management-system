package com.growvenus.issue_tracker;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "http://localhost:4200")
public class IssueController {

    @Autowired
    private IssueRepository repository;

    // 1. Create Issue (Returns 201 Created)
    @PostMapping
    public ResponseEntity<Issue> createIssue(@Valid @RequestBody Issue issue) {
        issue.setId(null); // Ensure new ID
        Issue savedIssue = repository.save(issue);
        return new ResponseEntity<>(savedIssue, HttpStatus.CREATED);
    }

    // 2. Get All Issues (Returns 200 OK)
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        return new ResponseEntity<>(repository.findAll(), HttpStatus.OK);
    }

    // 3. Get Issue by ID (Returns 200 OK or 404 Not Found)
    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(@PathVariable Long id) {
        Optional<Issue> issue = repository.findById(id);
        if (issue.isPresent()) {
            return new ResponseEntity<>(issue.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 4. Update Issue (Returns 200 OK or 404 Not Found)
    @PutMapping("/{id}")
    public ResponseEntity<Issue> updateIssue(@PathVariable Long id, @RequestBody Issue issueDetails) {
        Optional<Issue> issueData = repository.findById(id);

        if (issueData.isPresent()) {
            Issue issue = issueData.get();
            issue.setTitle(issueDetails.getTitle());
            issue.setDescription(issueDetails.getDescription());
            issue.setPriority(issueDetails.getPriority());
            issue.setStatus(issueDetails.getStatus());
            issue.setAssignee(issueDetails.getAssignee());
            return new ResponseEntity<>(repository.save(issue), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 5. Delete Issue (Returns 204 No Content or 404 Not Found)
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteIssue(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}