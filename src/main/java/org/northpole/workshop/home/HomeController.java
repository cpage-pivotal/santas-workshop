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

	private final Countdown countdown;

	HomeController(ChildService children, ToyCatalog toys, Wishlists wishlists, Countdown countdown) {
		this.children = children;
		this.toys = toys;
		this.wishlists = wishlists;
		this.countdown = countdown;
	}

	@GetMapping("/")
	String home(Model model) {
		model.addAttribute("summary", new WorkshopSummary(this.children.count(Standing.NICE),
				this.children.count(Standing.NAUGHTY), this.toys.count(), this.wishlists.count()));
		model.addAttribute("countdown", this.countdown.text(LocalDate.now()));
		return "index";
	}

}
