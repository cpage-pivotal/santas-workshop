package org.northpole.workshop.toys;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJdbcTest
@Import(ToyCatalog.class)
class ToyCatalogTests {

	@Autowired
	ToyCatalog catalog;

	@Test
	void catalogHasEveryToy() {
		assertThat(this.catalog.all()).hasSize(10)
			.extracting(Toy::name)
			.contains("Rocking horse", "Telescope", "Kite");
	}

	@Test
	void aToyWithNoStockIsNotInStock() {
		assertThat(this.catalog.all()).filteredOn(toy -> !toy.inStock())
			.extracting(Toy::name)
			.containsExactlyInAnyOrder("Chemistry set", "Snow sled");
	}

	@Test
	void catalogIsSortedCaseInsensitively() {
		List<Toy> toys = this.catalog.all();
		List<String> names = toys.stream().map(Toy::name).toList();
		
		assertThat(names).isSortedAccordingTo(String.CASE_INSENSITIVE_ORDER);
	}

}
