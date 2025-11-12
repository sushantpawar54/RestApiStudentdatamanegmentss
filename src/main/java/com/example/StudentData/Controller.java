package com.example.StudentData;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class Controller {

  
     @Autowired
     private Studentintrface studentintrface;

    @GetMapping("path")
    public List<StudentData> getMethodName() {
        return  studentintrface.getnames() ;
    }
    
    

    
}
