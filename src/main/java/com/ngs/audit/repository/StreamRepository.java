package com.ngs.audit.repository;

import com.ngs.audit.entity.Stream;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StreamRepository extends JpaRepository<Stream, Long> {
    List<Stream> findBySubsectionId(Long subsectionId);
}
