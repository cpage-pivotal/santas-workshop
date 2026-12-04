package org.northpole.workshop.children;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

interface ChildRepository extends ListCrudRepository<Child, Long> {

	List<Child> findAllByOrderByNameAsc();

	long countByStanding(Standing standing);

}
