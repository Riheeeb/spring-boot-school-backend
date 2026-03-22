package com.educationonline.backend.services;

import java.time.LocalDateTime;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.educationonline.backend.dtos.StudentProfileDto;
import com.educationonline.backend.dtos.teacherPublicCourses;
import com.educationonline.backend.entities.Courses;
import com.educationonline.backend.entities.Enrollment;
import com.educationonline.backend.entities.Streams;
import com.educationonline.backend.entities.StudentLevel;
import com.educationonline.backend.entities.students;
import com.educationonline.backend.repositories.*;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor


@Service
public class CourseService {

    private final StreamRepository streamRepository;
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final studentRepository studentRepository;
    private final teachersRepository teachersRepository;

    
    /*        TEACHER DASHBOARD 
         - createCourse()
         - updateCourse()
         - publishCourse()          validates course has lessons before publishing
         - unpublishCourse()
         - deleteCourse()
         - getCourseStudents()      list of enrolled students
         - getCourseStats()         total enrolled, avg progress, completed count
 
     */
    @Transactional
    public Courses createCourse(Courses course) {
        course.setPublished(false); // course created but still not visible to students
        return courseRepository.save(course);
    }

    @Transactional
    public Courses pulishCourse(Long courseId) {
        Courses course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalStateException("Course not found"));
        if (lessonRepository.countByCoursesId(courseId) == 0) {
            throw new IllegalStateException("Cannot publish course without lessons");
        }
        course.setPublished(true);
        return courseRepository.save(course);
    }

    @Transactional // hide course but not delete it
    public Courses unpublishCourse(Long courseId) {
        Courses course =courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalStateException("Course not found"));
        course.setPublished(false);
        return courseRepository.save(course);
    }

    @Transactional
    public void updateCourse(Long courseId, Courses updatedCourse) {
        Courses course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalStateException("Course not found"));
        course.setTitle(updatedCourse.getTitle());
        course.setStudentLevel(updatedCourse.getStudentLevel());
        course.setDescription(updatedCourse.getDescription());
        course.setStream(updatedCourse.getStream());
        courseRepository.save(course);
    }

     @Transactional
    public void deleteCourse(Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new IllegalStateException("Course not found " );
        }
        courseRepository.deleteById(courseId);
    }

    public List<Enrollment> getAllStudentsInCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }
/*
public CourseStatsDTO getCourseStats(Long courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
        long total     = enrollments.size();
        long completed = enrollments.stream()
                .filter(e -> e.getStatus() == Enrollment.Status.COMPLETED).count();
        double avg     = enrollments.stream()
                .mapToInt(Enrollment::getProgressPercent).average().orElse(0);
        return new CourseStatsDTO(total, completed, Math.round(avg));
    }
 */

    public Courses getCourseById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalStateException("Course not found"));
    }

    /** Published course only; used by public search / course view. */
    public Courses getPublishedCourseById(Long courseId) {
        return courseRepository.findByPublishedTrueAndId(courseId);
    }

    public List<Courses> getAllCoursesByTeacherId(Long teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }

    public Long countCoursesByTeacherId(Long teacherId) {
        return courseRepository.countByTeacherId(teacherId);
    }

    /* ORGANIZED LEARNING + OPEN LEARNING - Student Dashboard
      - enrollStudent()          student subscribes to a course
      - getEnrolledCourses()     All courses a student is enrolled in
      - getCourseProgress()      enrollment + lesson progress details
      - completeCourse()         
      - dropCourse()   
     */
     
      @Transactional
      public Enrollment enrollStudent(Long studentId, Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new IllegalStateException("Course not found");
        }
        if (!studentRepository.existsById(studentId)) {
            throw new IllegalStateException("Student not found");
        }
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new IllegalStateException("Already enrolled in this course");
        }
        
        students student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalStateException("Student not found"));
        Courses course = courseRepository.findByPublishedTrueAndId(courseId);

        return enrollmentRepository.save(Enrollment.builder().student(student).courses(course).build());
    }

    //All enroled courses for a student
    public List<Enrollment> getEnrolledCourses(Long studentId) { 
        return enrollmentRepository.findByStudentId(studentId);
    }

    //get progress details for a specific course only if enrolled
    public Enrollment getCourseProgress(Long studentId, Long courseId) {
        return enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new IllegalStateException(
                        "No enrollment found for student " + studentId + " in course " + courseId));
    }

     @Transactional
    public Enrollment completeCourse(Long studentId, Long courseId) {
        Enrollment enrollment = getCourseProgress(studentId, courseId);
        if (enrollment.getStatus() == Enrollment.EnrollmentStatus.COMPLETED) return enrollment; // idempotent
        enrollment.setStatus(Enrollment.EnrollmentStatus.COMPLETED);
        enrollment.setProgressPercent(100);
        enrollment.setCompletedAt(LocalDateTime.now());
        return enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void dropCourse(Long studentId, Long courseId) {
        Enrollment enrollment = getCourseProgress(studentId, courseId);
        enrollment.setStatus(Enrollment.EnrollmentStatus.DROPPED);
        enrollmentRepository.save(enrollment);
    }
/* 
    @Transactional
public Enrollment reEnroll(Long studentId, Long courseId, boolean continueProgress) {

    Enrollment existing = getCourseProgress(studentId, courseId);

    if (existing.getStatus() != Enrollment.EnrollmentStatus.DROPPED) {
        throw new IllegalStateException("Student is not dropped from this course.");
    }

    // Option 1 — continue from where they stopped
    existing.setStatus(Enrollment.EnrollmentStatus.ACTIVE);
    existing.setDroppedAt(null);
    existing.setDropCount(existing.getDropCount() + 1);

    if (continueProgress) {
    
    // record when they came back
    existing.setLastAccessedAt(LocalDateTime.now());

    // 2. recalculate progress percent based on actual completed lessons(in case lessons were added to the course while they were dropped)
    long totalLessons     = lessonRepository.countByCoursesId(courseId);
    long completedLessons = existing.getLessonProgresses()
            .stream()
            .filter(LessonProgress::getCompleted)
            .count();

    int recalculatedPercent = totalLessons == 0 ? 0
            : (int) ((completedLessons * 100) / totalLessons);

    existing.setProgressPercent(recalculatedPercent);

    // 3. keep all lesson progress exactly as it was —
    //    completed lessons stay completed,
    //    video positions are preserved so student resumes where they paused
    //    nothing else to change h
    }else{
    

    
    
     existing.setProgressPercent(0);
     existing.setPointsEarned(0);
      existing.setCompletedAt(null);}
    return enrollmentRepository.save(existing);
}*/
public List<Courses> getCourseByStream(Long streamId){

    return courseRepository.findByPublishedTrueAndStreamId(streamId);
}

public List<Courses> getCourseBySubject(Long subjectId){
    return courseRepository.findByPublishedTrueAndSubjectId(subjectId);
}

public List<Courses> getCourseByYear(String year){
    Streams stream = streamRepository.findByYear(year)
            .stream()
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Stream not found for year: " + year));
    return courseRepository.findByPublishedTrueAndStreamId(stream.getId());
}
// related with the endpoint /teachers/{teacherId}/courses?page=&size= to get only published courses with pagination for the student dashboard
@Transactional
public teacherPublicCourses getPublishedCoursesByTeacher(Long teacherId, int page, int size) {
     teachersRepository.findById(teacherId)
            .orElseThrow(() -> new IllegalStateException("Teacher not found"));

            // FOR TEACHER PROFILE JUST ADD HOW MANY VIDEO HE HAS AND DISPLAY IT 

            Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
            Page<Courses> coursePage = courseRepository
            .findByTeacherIdAndPublishedTrue(teacherId, pageable);
             return new teacherPublicCourses(
            coursePage.getTotalElements(),  
            coursePage.getContent()       
    );


}

public StudentProfileDto getStudentProfile(Long studentId) {
    List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
    if (enrollments.isEmpty()) return null; // new student with no enrollments yet
    // find the most enrolled subject 
    Map<Long, Long> subjectCount = enrollments.stream()
            .collect(Collectors.groupingBy(e -> e.getCourses().getSubject().getId(), Collectors.counting()));
    
            Long favoriteSubjectId = subjectCount.entrySet().stream()
            .max(Map.Entry.comparingByValue()).get().getKey();

            // find the latest course

            Enrollment latestEnrollment = enrollments.stream()
            .max(Comparator.comparing(Enrollment::getEnrolledAt)).get();
            
    Courses latestCourse = latestEnrollment.getCourses();
    return new StudentProfileDto(
            latestCourse.getStudentLevel(),
            latestCourse.getSubject().getId(),
            latestCourse.getStream().getYear().getId()
    );
            
}
public Page<Courses> getPopularCourses(Long studentId, StudentLevel studentLevel, Long streamId, List<Long> yearIds, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);

    StudentProfileDto profile = getStudentProfile(studentId);
    if (profile == null) {
        return courseRepository.findPopularCoursesForNewStudent(pageable);
        
    }
    return courseRepository.findPopularCourses(studentLevel, streamId, yearIds,studentId,  pageable);


}

public Page<Courses> getRecomendedCourses(Long studentId, int page, int size) {
    
    studentRepository.findById(studentId)
            .orElseThrow(() -> new IllegalStateException("Student not found"));
    Pageable pageable = PageRequest.of(page, size);
    StudentProfileDto profile = getStudentProfile(studentId);
    if (profile == null) {
        return courseRepository.findLatestCoursesForNewStudent(pageable);
        
    }
    return courseRepository.findRecomendedCourses(profile.studentLevel(),profile.streamId(), Arrays.asList(profile.yearId()),studentId,  pageable);

    
}

public Page<Courses> getLatestCourses( Long studentId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    Sort.by("createdAt").descending();

    StudentProfileDto profile = getStudentProfile(studentId);
    if (profile == null) {
        return courseRepository.findLatestCoursesForNewStudent(pageable);
        
    }

    return courseRepository.findLatestCourses(profile.studentLevel(),profile.streamId(), Arrays.asList(profile.yearId()),studentId,  pageable);
}
}
