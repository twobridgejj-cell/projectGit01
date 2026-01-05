package kr.co.ict.projectgit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainController {
    @RequestMapping("/hello.do")
    public String hello(Model model) {
        model.addAttribute("msg", "Hello World!");
        return "hello";
    }

}

