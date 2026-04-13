package com.example.REST;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@RequestMapping("/")
public class GeneralController {

    @GetMapping("")
    public RedirectView redirredirectToSwagger(){
        return new RedirectView("/swagger-ui/index.html");
    }

}
