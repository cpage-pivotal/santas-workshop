package org.northpole.workshop.home;

import java.time.LocalDate;

import org.northpole.workshop.children.ChildService;
import org.northpole.workshop.children.Standing;
import org.northpole.workshop.toys.ToyCatalog;
import org.northpole.workshop.wishes.Wishlists;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class HomeController {

	private final ChildService children;

	private final ToyCatalog toys;

	private final Wishlists wishlists;

	HomeController(ChildService children, ToyCatalog toys, Wishlists wishlists) {
		this.children = children;
		this.toys = toys;
		this.wishlists = wishlists;
	}

	@GetMapping("/")
	String home(Model model) {
		model.addAttribute("countdown", ChristmasCountdown.text(LocalDate.now()));
		model.addAttribute("summary", new WorkshopSummary(this.children.count(Standing.NICE),
				this.children.count(Standing.NAUGHTY), this.toys.count(), this.wishlists.count()));
		return "index";
	}

}
