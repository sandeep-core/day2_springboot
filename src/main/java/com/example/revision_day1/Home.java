package com.example.revision_day1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class Home {
    @GetMapping("/")
    public String root(){
        return "page";
    }
    @GetMapping("/contact")
    public String contact(){ return "contact";}
    @GetMapping("/about")
    public String about(){ return "about";}
}
