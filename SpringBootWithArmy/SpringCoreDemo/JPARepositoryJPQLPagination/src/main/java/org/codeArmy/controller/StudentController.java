package org.codeArmy.controller;

import org.codeArmy.entity.Student;
import org.codeArmy.service.StudentService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Slice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    // =========================================
    // 1. CREATE
    // =========================================

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        return ResponseEntity.ok(studentService.createStudent(student));
    }


    // =========================================
    // 2. GET BY ID
    // =========================================

    @GetMapping("/get")
    public ResponseEntity<Student> getStudent(@RequestParam Long id) {
        return ResponseEntity.ok(studentService.getStudent(id));
    }


    // =========================================
    // 3. GET ALL
    // =========================================

    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }


    // =========================================
    // 4. UPDATE
    // =========================================

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }


    // =========================================
    // 5. DELETE
    // =========================================

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }


    // =========================================
    // 6. DERIVED QUERIES
    // =========================================

    @GetMapping("/by-name")
    public ResponseEntity<List<Student>> getByName(@RequestParam String name) {
        return ResponseEntity.ok(studentService.findByName(name));
    }


    @GetMapping("/age-greater")
    public ResponseEntity<List<Student>> getByAge(@RequestParam Integer age) {
        return ResponseEntity.ok(studentService.findByAgeGreaterThan(age));
    }


    @GetMapping("/search")
    public ResponseEntity<List<Student>> search(@RequestParam String name) {
        return ResponseEntity.ok(studentService.findByNameContaining(name));
    }


    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<Student>> getByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(studentService.findByDepartmentId(departmentId));
    }


    // =========================================
    // 7. JPQL
    // =========================================

    @GetMapping("/jpql")
    public ResponseEntity<List<Student>> getByJPQL(@RequestParam Integer age) {
        return ResponseEntity.ok(studentService.getStudentsByJPQL(age));
    }


    // =========================================
    // 8. NATIVE QUERY
    // =========================================

    @GetMapping("/native")
    public ResponseEntity<List<Student>> getByNativeQuery(@RequestParam Integer age) {
        return ResponseEntity.ok(studentService.getStudentsByNativeQuery(age));
    }


    // =========================================
    // 9. EXPLICIT JOIN
    // =========================================

    @GetMapping("/explicit-join")
    public ResponseEntity<List<Student>> explicitJoin(@RequestParam String departmentName) {
        return ResponseEntity.ok(studentService.getStudentsByExplicitJoin(departmentName));
    }


    // =========================================
    // 10. IMPLICIT JOIN
    // =========================================

    @GetMapping("/implicit-join")
    public ResponseEntity<List<Student>> implicitJoin(@RequestParam String departmentName) {
        return ResponseEntity.ok(studentService.getStudentsByImplicitJoin(departmentName));
    }


    // =========================================
    // 11. JOIN FETCH
    // =========================================

    @GetMapping("/join-fetch")
    public ResponseEntity<List<Student>> joinFetch() {
        return ResponseEntity.ok(studentService.getStudentsWithDepartment());
    }


    // =========================================
    // 12. JPQL UPDATE
    // =========================================

    @PutMapping("/update-age")
    public ResponseEntity<String> updateAge(@RequestParam Long id, @RequestParam Integer age) {
        int updated = studentService.updateStudentAge(id, age);
        return ResponseEntity.ok(updated + " student record updated");
    }


    // =========================================
    // 13. JPQL DELETE
    // =========================================

    @DeleteMapping("/delete-by-age")
    public ResponseEntity<String> deleteByAge(@RequestParam Integer age) {
        int deleted = studentService.deleteStudentsByAge(age);
        return ResponseEntity.ok(deleted + " student records deleted");
    }


    // =========================================
    // 14. PAGE
    // =========================================

    @GetMapping("/page")
    public ResponseEntity<Page<Student>> getPage(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(studentService.getStudentsPage(page, size));
    }


    // =========================================
    // 15. SLICE
    // =========================================

    @GetMapping("/slice")
    public ResponseEntity<Slice<Student>> getSlice(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "18") Integer age) {
        return ResponseEntity.ok(studentService.getStudentsSlice(age, page, size));
    }


    // =========================================
    // 16. SORT ASCENDING
    // =========================================

    @GetMapping("/sort-asc")
    public ResponseEntity<List<Student>> sortAscending() {
        return ResponseEntity.ok(studentService.getStudentsAscending());
    }


    // =========================================
    // 17. SORT DESCENDING
    // =========================================

    @GetMapping("/sort-desc")
    public ResponseEntity<List<Student>> sortDescending() {
        return ResponseEntity.ok(studentService.getStudentsDescending());
    }


    // =========================================
    // 18. MULTIPLE SORTING
    // =========================================

    @GetMapping("/sort-multiple")
    public ResponseEntity<List<Student>> multipleSorting() {
        return ResponseEntity.ok(studentService.getStudentsMultipleSorting());
    }


    // =========================================
    // 19. PAGE + SORT
    // =========================================

    @GetMapping("/page-sort")
    public ResponseEntity<Page<Student>> pageWithSorting(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(studentService.getStudentsPageWithSorting(page, size));
    }


    // =========================================
    // 20. DYNAMIC SORTING
    // =========================================

    @GetMapping("/dynamic-sort")
    public ResponseEntity<Page<Student>> dynamicSorting(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(studentService.getStudentsDynamicSorting(page, size, sortBy, direction));
    }
}