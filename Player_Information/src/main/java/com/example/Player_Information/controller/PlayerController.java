package com.example.Player_Information.controller;

import com.example.Player_Information.dto.PlayerDTO;
import com.example.Player_Information.service.PlayerService;
import com.example.Player_Information.repository.IndexerRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlayerController {

    @Autowired
    private PlayerService service;

    @Autowired
    private IndexerRepository indexerRepo;


    @GetMapping("/")
    public String view(Model model) {

        if (!model.containsAttribute("playerDTO")) {
            model.addAttribute("playerDTO", new PlayerDTO());
        }


        model.addAttribute("evaluations", service.getAllEvaluations());


        model.addAttribute("indexers", indexerRepo.findAll());

        return "index";
    }


    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("playerDTO") PlayerDTO dto,
                       BindingResult result, Model model) {


        if (result.hasErrors()) {
            model.addAttribute("evaluations", service.getAllEvaluations());
            model.addAttribute("indexers", indexerRepo.findAll());
            return "index";
        }

        try {
            service.saveOrUpdate(dto);
        } catch (Exception e) {

            result.rejectValue("value", "error.playerDTO", e.getMessage());
            model.addAttribute("evaluations", service.getAllEvaluations());
            model.addAttribute("indexers", indexerRepo.findAll());
            return "index";
        }

        return "redirect:/";
    }


    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        try {

            PlayerDTO playerToEdit = service.getById(id);
            model.addAttribute("playerDTO", playerToEdit);


            model.addAttribute("evaluations", service.getAllEvaluations());
            model.addAttribute("indexers", indexerRepo.findAll());
        } catch (Exception e) {
            return "redirect:/?error=NotFound";
        }

        return "index";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            return "redirect:/?error=DeleteFailed";
        }
        return "redirect:/";
    }
}