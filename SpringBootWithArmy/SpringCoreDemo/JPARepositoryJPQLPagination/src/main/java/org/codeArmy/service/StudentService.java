package org.codeArmy.service;

import org.codeArmy.entity.Student;
import org.codeArmy.entity.Department;
import org.codeArmy.repository.StudentRepository;
import org.codeArmy.repository.DepartmentRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository) {

        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }


    // =========================================
    // 1. CREATE STUDENT
    // =========================================

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }


    // =========================================
    // 2. GET STUDENT BY ID
    // =========================================

    public Student getStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }


    // =========================================
    // 3. GET ALL STUDENTS
    // =========================================

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    // =========================================
    // 4. UPDATE STUDENT
    // =========================================

    public Student updateStudent(Long id, Student updatedStudent) {
        Student student = getStudent(id);
        student.setName(updatedStudent.getName());
        student.setAge(updatedStudent.getAge());
        if (updatedStudent.getDepartment() != null) {
            Long departmentId = updatedStudent.getDepartment().getId();
            Department department = departmentRepository.findById(departmentId).orElseThrow(() -> new RuntimeException("Department not found"));
            student.setDepartment(department);
        }
        return studentRepository.save(student);
    }


    // =========================================
    // 5. DELETE STUDENT
    // =========================================

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }


    // =========================================
    // 6. DERIVED QUERY EXAMPLES
    // =========================================

    public List<Student> findByName(String name) {
        return studentRepository.findByName(name);
    }

    public List<Student> findByAgeGreaterThan(Integer age) {
        return studentRepository.findByAgeGreaterThan(age);
    }

    public List<Student> findByNameContaining(String name) {
        return studentRepository.findByNameContaining(name);
    }

    public List<Student> findByDepartmentId(Long departmentId) {
        return studentRepository.findByDepartment_Id(departmentId);
    }


    // =========================================
    // 7. JPQL EXAMPLES
    // =========================================

    public List<Student> getStudentsByJPQL(Integer age) {
        return studentRepository.getStudentsByAge(age);
    }


    // =========================================
    // 8. NATIVE QUERY EXAMPLE
    // =========================================

    public List<Student> getStudentsByNativeQuery(Integer age) {
        return studentRepository.getStudentsNative(age);
    }


    // =========================================
    // 9. EXPLICIT JOIN
    // =========================================

    public List<Student> getStudentsByExplicitJoin(String departmentName) {
        return studentRepository.findStudentsByExplicitJoin(departmentName);
    }


    // =========================================
    // 10. IMPLICIT JOIN
    // =========================================

    public List<Student> getStudentsByImplicitJoin(String departmentName) {
        return studentRepository.findStudentsByImplicitJoin(departmentName);
    }


    // =========================================
    // 11. JOIN FETCH
    // =========================================

    public List<Student> getStudentsWithDepartment() {
        return studentRepository.getStudentsWithDepartment();
    }


    // =========================================
    // 12. UPDATE USING JPQL
    // =========================================

    @Transactional
    public int updateStudentAge(Long id, Integer age) {
        return studentRepository.updateStudentAge(id, age);
    }


    // =========================================
    // 13. DELETE USING JPQL
    // =========================================

    @Transactional
    public int deleteStudentsByAge(Integer age) {
        return studentRepository.deleteStudentsByAge(age);
    }


    // =========================================
    // 14. PAGINATION - PAGE
    // =========================================

    public Page<Student> getStudentsPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }


    // =========================================
    // 15. PAGINATION - SLICE
    // =========================================

    public Slice<Student> getStudentsSlice(Integer age, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAllByAgeGreaterThan(age, pageable);
    }


    // =========================================
    // 16. SORTING ASCENDING
    // =========================================

    public List<Student> getStudentsAscending() {
        Sort sort = Sort.by("name").ascending();
        return studentRepository.findAll(sort);
    }


    // =========================================
    // 17. SORTING DESCENDING
    // =========================================

    public List<Student> getStudentsDescending() {
        Sort sort = Sort.by("age").descending();
        return studentRepository.findAll(sort);
    }


    // =========================================
    // 18. MULTIPLE SORTING
    // =========================================

    public List<Student> getStudentsMultipleSorting() {
        Sort sort = Sort.by(Sort.Order.asc("name"), Sort.Order.desc("age"));
        return studentRepository.findAll(sort);
    }


    // =========================================
    // 19. PAGINATION + SORTING
    // =========================================

    public Page<Student> getStudentsPageWithSorting(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("age").descending());
        return studentRepository.findAll(pageable);
    }


    // =========================================
    // 20. DYNAMIC SORTING
    // =========================================

    public Page<Student> getStudentsDynamicSorting(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return studentRepository.findAll(pageable);
    }
}