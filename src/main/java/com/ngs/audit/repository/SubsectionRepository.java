package com.ngs.audit.repository;

import com.ngs.audit.entity.Subsection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubsectionRepository extends JpaRepository<Subsection, Long> {
    List<Subsection> findBySectionId(Long sectionId);
}
