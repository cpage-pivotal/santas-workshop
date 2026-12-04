package org.northpole.workshop.children;

import org.northpole.workshop.wishes.Wishlists;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/children")
class ChildrenController {

	private final ChildService children;

	private final Wishlists wishlists;

	ChildrenController(ChildService children, Wishlists wishlists) {
		this.children = children;
		this.wishlists = wishlists;
	}

	@GetMapping
	String list(Model model) {
		model.addAttribute("children", this.children.all());
		return "children/list";
	}

	@GetMapping("/{id}")
	String detail(@PathVariable long id, Model model) {
		Child child = this.children.find(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No child " + id));
		model.addAttribute("child", child);
		model.addAttribute("wishlist", this.wishlists.of(child.id()));
		return "children/detail";
	}

}
