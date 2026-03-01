package com.telusko.simpleWebApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Controller
public class HomeController {

    @RequestMapping("/")
//    @ResponseBody
    public String greet(){
        return "Welcome This is your homepage Sir..";
    }


    @RequestMapping("/about")
    public String about(){
        return "This is the response from about request..";
    }
}
