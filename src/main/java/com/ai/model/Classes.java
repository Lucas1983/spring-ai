package com.ai.model;

import java.util.List;
import java.util.UUID;

import lombok.Data;

@Data
public class Classes {

    private UUID id;
    private String name;
    private String description; 
    private Teacher teacher;
    private List<Student> students;


}
