package org.northpole.workshop.toys;

import org.springframework.data.annotation.Id;

/** A toy the workshop makes, and how many are on the shelves. */
public record Toy(@Id Long id, String name, String category, int stock) {

	public boolean inStock() {
		return this.stock > 0;
	}

}
