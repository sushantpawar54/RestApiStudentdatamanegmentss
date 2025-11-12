package com.example.StudentData;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;


@Service
public class StudenService implements Studentintrface {


     List<StudentData> list=new ArrayList<>();


     public StudenService(){

        list.add(new StudentData("om","9438232343"));

        list.add(new StudentData("Sushant","94382323"));
     }


    @Override
    public List<StudentData> getnames() {

        return list;
    }
    
}
