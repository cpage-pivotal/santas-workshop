package org.northpole.workshop.toys;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class ToysController {

	private final ToyCatalog catalog;

	ToysController(ToyCatalog catalog) {
		this.catalog = catalog;
	}

	@GetMapping("/toys")
	String catalog(Model model) {
		model.addAttribute("toys", this.catalog.all());
		return "toys/list";
	}

}
