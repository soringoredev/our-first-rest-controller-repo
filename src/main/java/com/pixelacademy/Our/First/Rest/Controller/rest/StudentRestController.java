package com.pixelacademy.Our.First.Rest.Controller.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentRestController {

    @GetMapping("/abcd")
    public String say1() {
        return "Departament abcd";
    }

    @GetMapping("/abcde")
    public String say2() {
        return "Departament abcde";
    }

    @GetMapping("/abcdef")
    public String say3() {
        return "Departament abcdef";
    }

    @GetMapping("/abcdefg")
    public String say4() {
        return "Departament abcdefg";
    }
}
