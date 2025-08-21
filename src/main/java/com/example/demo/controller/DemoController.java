package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("demo")
public class DemoController {

    @GetMapping("/hello")
    public String HelloDemo(){
        return "Hello, Demo!";
    }

    @GetMapping("/bye")
    public String ByeDemo(){
        return "Bye, see you tomorrow!";
    }
}
