package com.growvenus.issue_tracker;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {
    // Spring creates the SQL for these automatically based on the name!
    List<Issue> findByStatus(String status); 
}