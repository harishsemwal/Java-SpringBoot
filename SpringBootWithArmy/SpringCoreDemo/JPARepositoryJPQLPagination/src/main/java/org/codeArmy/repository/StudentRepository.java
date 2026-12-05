package org.codeArmy.repository;

import org.codeArmy.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // =========================================
    // 1. DERIVED QUERY METHODS
    // =========================================

    List<Student> findByName(String name);

    List<Student> findByAge(Integer age);

    List<Student> findByAgeGreaterThan(Integer age);

    List<Student> findByAgeLessThan(Integer age);

    List<Student> findByAgeGreaterThanEqual(Integer age);

    List<Student> findByAgeBetween(Integer min, Integer max);

    List<Student> findByNameContaining(String name);

    List<Student> findByNameStartingWith(String name);

    List<Student> findByNameEndingWith(String name);

    List<Student> findByNameAndAge(String name, Integer age);

    List<Student> findByNameOrAge(String name, Integer age);

    List<Student> findByAgeOrderByNameAsc(Integer age);

    List<Student> findByAgeOrderByNameDesc(Integer age);

    List<Student> findByDepartment_Id(Long departmentId);

    List<Student> findByDepartment_DepartmentName(String departmentName);


    // =========================================
    // 2. JPQL QUERIES
    // =========================================

    // Get all students
    @Query("SELECT s FROM Student s")
    List<Student> getAllStudents();

    // Find by ID
    @Query("SELECT s FROM Student s WHERE s.id = :id")
    Student getStudentById(@Param("id") Long id);

    // Find by name
    @Query("SELECT s FROM Student s WHERE s.name = :name")
    List<Student> getStudentsByName(@Param("name") String name);

    // Age greater than
    @Query("SELECT s FROM Student s WHERE s.age > :age")
    List<Student> getStudentsByAge(@Param("age") Integer age);

    // LIKE query
    @Query("SELECT s FROM Student s WHERE s.name LIKE %:name%")
    List<Student> searchStudents(@Param("name") String name);

    // IN query
    @Query("SELECT s FROM Student s WHERE s.age IN :ages")
    List<Student> findStudentsByAges(@Param("ages") List<Integer> ages);

    // BETWEEN query
    @Query("SELECT s FROM Student s WHERE s.age BETWEEN :min AND :max")
    List<Student> findStudentsBetweenAges(@Param("min") Integer min, @Param("max") Integer max);

    // Count students
    @Query("SELECT COUNT(s) FROM Student s")
    Long countStudents();

    // =========================================
    // 3. NATIVE SQL QUERIES
    // =========================================

    @Query(value = "SELECT * FROM student", nativeQuery = true)
    List<Student> getAllStudentsNative();

    @Query(value = "SELECT * FROM student WHERE age > :age", nativeQuery = true)
    List<Student> getStudentsNative(@Param("age") Integer age);

    @Query(value = "SELECT * FROM student WHERE name LIKE %:name%", nativeQuery = true)
    List<Student> searchStudentsNative(@Param("name") String name);

    @Query(value = "SELECT COUNT(*) FROM student", nativeQuery = true)
    Long countStudentsNative();


    // =========================================
    // 4. EXPLICIT JOIN
    // =========================================

    @Query("""
                SELECT s
                FROM Student s
                JOIN s.department d
                WHERE d.departmentName = :departmentName
            """)
    List<Student> findStudentsByExplicitJoin(@Param("departmentName") String departmentName);


    // =========================================
    // 5. IMPLICIT JOIN
    // =========================================

    @Query("""
                SELECT s
                FROM Student s
                WHERE s.department.departmentName = :departmentName
            """)
    List<Student> findStudentsByImplicitJoin(@Param("departmentName") String departmentName);


    // =========================================
    // 6. INNER JOIN
    // =========================================

    @Query("""
                SELECT s
                FROM Student s
                INNER JOIN s.department d
            """)
    List<Student> getStudentsUsingInnerJoin();


    // =========================================
    // 7. LEFT JOIN
    // =========================================

    @Query("""
                SELECT s
                FROM Student s
                LEFT JOIN s.department d
            """)
    List<Student> getStudentsUsingLeftJoin();


    // =========================================
    // 8. JOIN FETCH
    // =========================================

    @Query("""
                SELECT s
                FROM Student s
                JOIN FETCH s.department
            """)
    List<Student> getStudentsWithDepartment();


    // =========================================
    // 9. JPQL PROJECTION
    // =========================================

    @Query("""
                SELECT s.name, s.age, d.departmentName
                FROM Student s
                JOIN s.department d
            """)
    List<Object[]> getStudentDepartmentDetails();


    // =========================================
    // 10. UPDATE QUERY
    // =========================================

    @Modifying
    @Query("""
                UPDATE Student s
                SET s.age = :age
                WHERE s.id = :id
            """)
    int updateStudentAge(@Param("id") Long id, @Param("age") Integer age);


    // =========================================
    // 11. DELETE QUERY
    // =========================================

    @Modifying
    @Query("DELETE FROM Student s WHERE s.age < :age")
    int deleteStudentsByAge(@Param("age") Integer age);


    // =========================================
    // 12. PAGINATION - PAGE
    // =========================================

    Page<Student> findByAgeGreaterThan(Integer age, Pageable pageable);


    // =========================================
    // 13. PAGINATION - SLICE
    // =========================================

    Slice<Student> findAllByAgeGreaterThan(Integer age, Pageable pageable);
}