package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Course {

    public String getCourseName() {
        return "Autowiring using Spring Framework (Annotation)";
    }
}
