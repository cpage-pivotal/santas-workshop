package org.northpole.workshop.children;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

/** The list: every child, and who is nice or naughty. */
@Service
public class ChildService {

	private final ChildRepository children;

	ChildService(ChildRepository children) {
		this.children = children;
	}

	public List<Child> all() {
		return this.children.findAllByOrderByNameAsc();
	}

	public Optional<Child> find(long id) {
		return this.children.findById(id);
	}

	public long count(Standing standing) {
		return this.children.countByStanding(standing);
	}

}
