package com.example.AIMath.modules.submission.repository;

import com.example.AIMath.modules.submission.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long>
{

}
