package com.codewithmosh.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @Value("${spring.application.name}")
    private String appName;

    @RequestMapping("/")
    public String index() {
        String viewName=getViewName(); 
        System.out.println("Application Name: "+appName);
        return viewName+".html";
    }

    private String getViewName(){
        return "index";
    }
}
