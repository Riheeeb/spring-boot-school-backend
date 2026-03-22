package com.educationonline.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.educationonline.backend.entities.Lessons;

public interface LessonRepository extends JpaRepository<Lessons, Long> {

    Long countByCoursesId(Long courseId);

    @Query("""
            SELECT DISTINCT l FROM Lessons l
            JOIN FETCH l.courses c
            JOIN FETCH c.teacher t
            JOIN FETCH t.userT u
            LEFT JOIN FETCH l.resource r
            WHERE c.published = true
            AND (LOWER(l.title) LIKE LOWER(CONCAT('%', :q, '%'))
                 OR (l.content IS NOT NULL AND LOWER(l.content) LIKE LOWER(CONCAT('%', :q, '%'))))
            ORDER BY l.title
            """)
    List<Lessons> searchPublishedLessonsByTitleOrContent(@Param("q") String q);

}
