package com.shivam.DemoApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
@Component
//Marks Dev as a Spring-managed bean. Spring automatically
//creates 1 instance.
public class Dev {
    @Autowired
    private Laptop l;

    public void build(){
        l.compile();
        System.out.println("hello worldddd...");
    }
}
