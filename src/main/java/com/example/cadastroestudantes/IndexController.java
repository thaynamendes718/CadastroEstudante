package com.example.cadastroestudantes;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class IndexController {
    public IndexController() {

    }


    @GetMapping("/inicio")
    public String inicio(Model model){
        model.addAttribute("estudante", "Thayná");
        model.addAttribute("frase", "Hi, UpperSiders!! XOXO Gossip Girl");
        model.addAttribute("dev", true);

        var estudantes = List.of("Thayná", "Isabele", "Vitoria", "Livia", "Maiana");
        model.addAttribute("estudantes", estudantes);


        return "index";
    }
}

