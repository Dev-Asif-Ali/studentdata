package com.kashcoder.student.service;

import com.kashcoder.student.dto.AddStudentRequestDTO;
import com.kashcoder.student.dto.StudentDTO;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
public interface StudentService {
   List<StudentDTO> getAllStudents();
   StudentDTO getStudent(Long id);
   StudentDTO createNewStudent(AddStudentRequestDTO studentDTO);

    void deleteStudent(Long studentId);

    StudentDTO updateStudent(Long studentId, AddStudentRequestDTO studentDTO);

    StudentDTO patchStudent(Long studentId, Map<String, Object> updateFields);
}
