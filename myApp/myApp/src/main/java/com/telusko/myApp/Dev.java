package com.telusko.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {


    //Setter injection

//    @Autowired
//    public void setLaptop(Laptop laptop){
//        this.laptop = laptop;
//    }

    //Constructor injection
//    public Dev(Laptop laptop){
//        this.laptop = laptop;
//    }

    @Autowired //Field injection
    @Qualifier("laptop")
    private Computer comp;
    public void build(){
        comp.compile();
        System.out.println("Working on Awesome project..");
    }

}
