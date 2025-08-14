package com.ngs.audit.repository;

import com.ngs.audit.entity.AuditAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AuditAnswerRepository extends JpaRepository<AuditAnswer, Long> {
    List<AuditAnswer> findByAuditId(Long auditId);

    // not used (calculating using the findById and stream)
    @Query("""
        SELECT COALESCE(SUM(qo.optionValue), 0)
        FROM AuditAnswer aa
        LEFT JOIN aa.selectedOption qo
        WHERE aa.audit.id = :auditId
    """)
    BigDecimal sumScoreByAudit(@Param("auditId") Long auditId);

    @Query(value = """
      SELECT COALESCE(SUM(t.max_per_question), 0) AS max_possible_score
      FROM (
        SELECT q.id AS question_id,
               COALESCE(MAX(qo.option_value), 0) AS max_per_question
        FROM audits a
        JOIN assessment_types at   ON at.id = a.assessment_type_id
        JOIN sections s            ON s.assessment_type_id = at.id
        JOIN subsections ss        ON ss.section_id        = s.id
        JOIN streams st            ON st.subsection_id     = ss.id
        JOIN questions q           ON q.stream_id          = st.id
        LEFT JOIN question_options qo ON qo.question_id    = q.id
        WHERE a.id = :auditId
          AND (at.is_active  = TRUE)
          AND (s.is_active   = TRUE)
          AND (ss.is_active  = TRUE)
          AND (st.is_active  = TRUE)
          AND (q.is_active   = TRUE)
        GROUP BY q.id
      ) t
    """, nativeQuery = true)
    BigDecimal findMaxPossibleScoreByAuditId(@Param("auditId") Long auditId);


}
