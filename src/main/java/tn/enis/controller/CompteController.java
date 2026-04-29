package tn.enis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import tn.enis.entity.Client;
import tn.enis.entity.Compte;
import tn.enis.service.ClientService;
import tn.enis.service.CompteService;

@Controller
@RequestMapping("/comptes")
@RequiredArgsConstructor
public class CompteController {

	private final CompteService compteService;
	private final ClientService clientService;

	@GetMapping
	public String findAll(Model model) {
		model.addAttribute("comptes", compteService.findAll());
		model.addAttribute("compte", new Compte());
		model.addAttribute("clients", clientService.findAll());
		return "comptes";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute Compte compte, @RequestParam Integer clientId) {
		Client client = clientService.findById(clientId);
		compte.setClient(client);
		compteService.save(compte);
		return "redirect:/comptes";
	}

	@GetMapping("/edit/{rib}")
	public String edit(@PathVariable Integer rib, Model model) {
		model.addAttribute("comptes", compteService.findAll());
		model.addAttribute("compte", compteService.findById(rib));
		model.addAttribute("clients", clientService.findAll());
		return "comptes";
	}

	@PostMapping("/delete")
	@ResponseBody
	public String delete(@RequestParam Integer rib) {
		compteService.deleteById(rib);
		return "ok";
	}

	@GetMapping("/all-json")
	@ResponseBody
	public Object allJson() {
		return compteService.findAll();
	}
}