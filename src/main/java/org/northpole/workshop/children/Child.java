package org.northpole.workshop.children;

import org.springframework.data.annotation.Id;

/** A child on Santa's list. */
public record Child(@Id Long id, String name, String city, Standing standing) {

	public boolean nice() {
		return this.standing == Standing.NICE;
	}

}
