package com.ashish.Docker_Deployment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("hello")
    public String hello(){
        return  "This api is working in docker ";
    }
}
