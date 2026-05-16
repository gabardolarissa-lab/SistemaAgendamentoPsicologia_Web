package com.caio.agendamentopsicologia.controller;

import com.caio.agendamentopsicologia.model.Consulta;
import com.caio.agendamentopsicologia.repository.ConsultaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ConsultaController {

    private final ConsultaRepository consultaRepository;

    public ConsultaController(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    @GetMapping("/")
    public String menu() {
        return "index";
    }

    @GetMapping("/agendamento")
    public String agendamento(Model model) {
        model.addAttribute("consulta", new Consulta());
        return "agendamento";
    }

    @PostMapping("/salvar")
    public String salvar(Consulta consulta) {
        consultaRepository.save(consulta);
        return "redirect:/consultas";
    }

    @GetMapping("/consultas")
    public String consultas(Model model) {
        model.addAttribute("consultas", consultaRepository.findAll());
        return "consultas";
    }
}