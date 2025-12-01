package com.kashcoder.student.service;

import com.kashcoder.student.dto.AddStudentRequestDTO;
import com.kashcoder.student.dto.StudentDTO;
import com.kashcoder.student.entity.StudentEntity;
import com.kashcoder.student.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

   private final StudentRepo  studentRepo;
   private final ModelMapper modelMapper;

   @Override
    public List<StudentDTO> getAllStudents() {
        List<StudentEntity> studentEntities = studentRepo.findAll();
        return  studentEntities.stream().map(studentEntity -> modelMapper.map(studentEntity, StudentDTO.class)).toList();
    }
    @Override
    public StudentDTO getStudent(Long id) {
        StudentEntity studentEntity =  studentRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("No student found with id " + id));
        return modelMapper.map(studentEntity, StudentDTO.class);
    }

    @Override
    public StudentDTO createNewStudent(AddStudentRequestDTO studentDTO) {
       StudentEntity student =  modelMapper.map(studentDTO, StudentEntity.class);
       StudentEntity Student = studentRepo.save(student);
        return modelMapper.map(Student , StudentDTO.class);
    }

    @Override
    public void deleteStudent(Long studentId) {
       if(!studentRepo.existsById(studentId)){
           throw new IllegalArgumentException("No student found with id " + studentId);
       }
       studentRepo.deleteById(studentId);

    }

    @Override
    public StudentDTO updateStudent(Long studentId, AddStudentRequestDTO studentDTO) {
       //find if student exist or not
       StudentEntity student = studentRepo.findById(studentId)
                       .orElseThrow(()-> new IllegalArgumentException("No student found with id " + studentId));
       //now what ever the body is sent by the user to update map it to the student entity
        // now we have all updation info inside the student entity
        modelMapper.map(studentDTO, student);
        //now save the info and store the result in the student entity
        student =  studentRepo.save(student);
        //finally as we need to return the student dto we need map the student entity back to the sudent repo
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO patchStudent(Long studentId, Map<String, Object> updateFields) {
        //check if student exists
        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(()-> new IllegalArgumentException("No student found with id " + studentId));
        //check which field user want to update
       updateFields.forEach((fieldName, fieldValue) -> {
           switch (fieldName) {
               case "name": student.setName((String) fieldValue); break;
               case "email": student.setEmail((String) fieldValue); break;
               default: throw new IllegalArgumentException("Invalid field name " + fieldName);
           }
       });
       //save the student in database and update the student entity as well
       StudentEntity savedStudent = studentRepo.save(student);
       //use modelmapper to return studentdto instead of student entity
       return modelMapper.map(savedStudent, StudentDTO.class);
    }
}
