package tn.enis.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import tn.enis.entity.Client;
import tn.enis.service.ClientService;

@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("client", new Client());
        return "clients";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Client client) {
        clientService.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("client", clientService.findById(id));
        return "clients";
    }

    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer id) {
        clientService.deleteById(id);
        return "ok";
    }

    @GetMapping("/search")
    @ResponseBody
    public List<Client> search(@RequestParam String term) {
        return clientService.search(term);
    }
}