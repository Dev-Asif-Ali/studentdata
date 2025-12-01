package com.kashcoder.student.cotroller;

import com.kashcoder.student.dto.AddStudentRequestDTO;
import com.kashcoder.student.dto.StudentDTO;
import com.kashcoder.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getStudents() {
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
        //shortform
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable("id") Long studentId) {
        return ResponseEntity.ok(studentService.getStudent(studentId));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> createStudent(@RequestBody AddStudentRequestDTO studentDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(studentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable("id") Long studentId) {
        studentService.deleteStudent(studentId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentById(@PathVariable("id") Long studentId, @RequestBody AddStudentRequestDTO studentDTO) {
        return ResponseEntity.ok(studentService.updateStudent(studentId, studentDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> patchStudentById(@PathVariable("id") Long studentId, @RequestBody Map<String, Object> updateFields) {
        return ResponseEntity.ok(studentService.patchStudent(studentId, updateFields));
    }
}
