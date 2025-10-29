package teste1.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class confirmacaoController {
    @GetMapping("/confirmacao")
    public String confirmacao(){
        return "confirmacao";
    }
}
