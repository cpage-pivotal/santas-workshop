package org.northpole.workshop.toys;

import java.util.List;

import org.springframework.stereotype.Service;

/** The toy catalog, in alphabetical order. */
@Service
public class ToyCatalog {

	private final ToyRepository toys;

	ToyCatalog(ToyRepository toys) {
		this.toys = toys;
	}

	public List<Toy> all() {
		return this.toys.catalog();
	}

	public long count() {
		return this.toys.count();
	}

}
