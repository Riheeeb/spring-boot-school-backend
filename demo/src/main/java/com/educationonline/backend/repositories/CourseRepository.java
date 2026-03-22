package com.educationonline.backend.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.educationonline.backend.entities.Courses;
import com.educationonline.backend.entities.StudentLevel;

public interface CourseRepository extends JpaRepository<Courses, Long> {

    List<Courses> findByTeacherId(Long teacherId);
    
    Courses findByPublishedTrueAndId(Long courseId);

    List<Courses> findByPublishedTrueAndStreamId(Long streamId);

    List<Courses> findByPublishedTrueAndSubjectId(Long subjectId);

    
long countByTeacherId(Long teacherId);

// what students see: only published courses
long countByTeacherIdAndPublishedTrue(Long teacherId);

// count published courses in a specific stream
long countByStreamIdAndPublishedTrue(Long streamId);

 Page<Courses> findByTeacherIdAndPublishedTrue(Long teacherId, Pageable pageable);

 // POPULAR COURSES - ordered by number of students enrolled
@Query("""
SELECT c FROM Courses c
JOIN c.Years y
WHERE c.published = true
AND c.studentLevel = :studentLevel
AND c.stream.id = :streamId
AND y.id = :yearIds
And c.id NOT IN (SELECT e.course.id FROM Enrollment e WHERE e.student.id = :studentId)
ORDER BY SIZE(c.enrollments) DESC
""")

Page<Courses> findPopularCourses(
        @Param("studentLevel") StudentLevel studentLevel,
        @Param("streamId") Long streamId,
        @Param("yearIds") List<Long> yearIds,
        @Param("studentId") Long studentId,
        Pageable pageable
);
            
            
 //RECOMENDED COURSES - based on STUDENT level, subjects, stream
@Query("""
SELECT c FROM Courses c
JOIN c.Years y 
WHERE c.published = true
AND c.studentLevel = :studentLevel 
AND c.stream.id = :streamId
AND y.id = :yearIds
And c.id NOT IN (SELECT e.course.id FROM Enrollment e WHERE e.student.id = :studentId)
ORDER BY c.enrollments.size DESC
        """)
Page<Courses> findRecomendedCourses(
        @Param("studentLevel") StudentLevel studentLevel,
        @Param("streamId") Long streamId,
        @Param("yearIds") List<Long> yearIds,
        @Param("studentId") Long studentId,
        Pageable pageable
);

//LATEST COURSES - based on STUDENT level, year, stream and ordred by creation date
@Query("""
SELECT c FROM Courses c
JOIN c.Years y 
WHERE c.published = true
AND c.studentLevel = :studentLevel 
AND c.stream.id = :streamId
AND y.id = :yearIds
And c.id NOT IN (SELECT e.course.id FROM Enrollment e WHERE e.student.id = :studentId)
ORDER BY c.createdAt DESC
        """)
Page<Courses> findLatestCourses(
        @Param("studentLevel") StudentLevel studentLevel,
        @Param("streamId") Long streamId,
        @Param("yearIds") List<Long> yearIds,
        @Param("studentId") Long studentId,
        Pageable pageable
);

//WHEN STUDENT HAS NO ENROLLMENT YET
@Query("""
SELECT c FROM Courses c
WHERE c.published = true
ORDER BY SIZE(c.enrollments) DESC
        """)
Page<Courses> findPopularCoursesForNewStudent(Pageable pageable);
@Query("""
SELECT c FROM Courses c
WHERE c.published = true
ORDER BY c.createdAt DESC
        """)
Page<Courses> findLatestCoursesForNewStudent(Pageable pageable);

    @Query("""
            SELECT DISTINCT c FROM Courses c
            LEFT JOIN FETCH c.lesson l
            LEFT JOIN FETCH l.resource
            WHERE c.teacher.id = :teacherId AND c.published = true
            """)
    List<Courses> findPublishedByTeacherIdWithLessonsAndResources(@Param("teacherId") Long teacherId);

    @Query("""
            SELECT DISTINCT c FROM Courses c
            JOIN FETCH c.teacher t
            JOIN FETCH t.userT u
            WHERE c.published = true
            AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :q, '%'))
                 OR (c.description IS NOT NULL AND LOWER(c.description) LIKE LOWER(CONCAT('%', :q, '%'))))
            ORDER BY c.title
            """)
    List<Courses> searchPublishedByTitleOrDescription(@Param("q") String q);

}
