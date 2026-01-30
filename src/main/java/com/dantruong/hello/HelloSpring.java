package com.dantruong.hello;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloSpring {
    @GetMapping("/hello")
    public  String sayHello(Model model){
        model.addAttribute("msg","Hello spring");
        return "index";
    }
}
