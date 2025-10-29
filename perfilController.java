package teste1.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class perfilController {
    @GetMapping("/perfil")
    public String perfil() {
        return "perfil";
    }
    
    
}