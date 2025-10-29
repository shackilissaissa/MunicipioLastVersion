package teste1.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class cadastroController {
    @GetMapping("/cadastro")
    public String cadastro(){
        return "cadastro";
    }
}
