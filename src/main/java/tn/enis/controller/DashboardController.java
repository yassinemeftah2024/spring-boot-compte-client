package tn.enis.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.RequiredArgsConstructor;
import tn.enis.service.ClientService;
import tn.enis.service.CompteService;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final ClientService clientService;
    private final CompteService compteService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalClients", clientService.count());
        model.addAttribute("totalComptes", compteService.count());
        model.addAttribute("totalDepots", compteService.sumSolde());
        
        // Mock current time for "Dernière Session"
        model.addAttribute("currentTime", LocalDateTime.now());

        return "dashboard";
    }
}
