package com.campus.cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.cms.model.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
}
