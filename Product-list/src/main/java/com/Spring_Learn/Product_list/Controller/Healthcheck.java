package com.Spring_Learn.Product_list.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Healthcheck {
    @GetMapping("check")
    public String healthcheck(){
        return "ok";
    }
}
