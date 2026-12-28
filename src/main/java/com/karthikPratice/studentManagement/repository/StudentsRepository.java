
package com.karthikPratice.studentManagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.karthikPratice.studentManagement.model.Students;

public interface StudentsRepository extends JpaRepository<Students, Long> {

        boolean existsByEmailIgnoreCase(String email);

        boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

        Page<Students> findByActiveTrue(Pageable pageable);

        List<Students> findByActiveTrue();

        @Query(value = """
                        SELECT DISTINCT s
                        FROM Students s
                        JOIN s.enrollments e
                        """, countQuery = """
                        SELECT COUNT(DISTINCT s)
                        FROM Students s
                        JOIN s.enrollments e
                        """)
        Page<Students> findEnrolledStudents(Pageable pageable);

        @EntityGraph(attributePaths = { "enrollments", "enrollments.course" })
        @Query("""
                        SELECT DISTINCT s
                        FROM Students s
                        WHERE s.id IN :studentIds
                        """)
        List<Students> findEnrolledStudentsWithDetails(
                        @Param("studentIds") List<Long> studentIds);

        @Query("""
                        SELECT DISTINCT s
                        FROM Students s
                        JOIN FETCH s.enrollments e
                        JOIN FETCH e.course c
                        WHERE s.id = :id
                        """)
        Optional<Students> findEnrolledStudentCourseDetails(
                        @Param("id") Long id);

        @Query("""
                        SELECT COUNT(DISTINCT s.id)
                        FROM Students s
                        JOIN s.enrollments e
                        """)
        long countDistinctEnrolledStudents();
}
