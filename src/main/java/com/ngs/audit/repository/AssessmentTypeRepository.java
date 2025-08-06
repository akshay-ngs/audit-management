package com.ngs.audit.repository;

import com.ngs.audit.entity.AssessmentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentTypeRepository extends JpaRepository<AssessmentType, Long> {
    List<AssessmentType> findByIsActiveTrueOrderById();
    Optional<AssessmentType> findByTypeName(String typeName);
    boolean existsByTypeName(String typeName);
}
