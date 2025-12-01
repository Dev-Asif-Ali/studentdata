package com.kashcoder.student.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //will generate  getters and setters on its own.
@AllArgsConstructor // will generate the constructor on its own using the lombok
@NoArgsConstructor
public class StudentDTO {
    private Long id;
    private String name;
    private String email;
}
