package org.northpole.workshop.toys;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

interface ToyRepository extends ListCrudRepository<Toy, Long> {

	@Query("SELECT * FROM toy ORDER BY LOWER(name)")
	List<Toy> catalog();


}
