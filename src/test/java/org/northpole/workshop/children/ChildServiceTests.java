package org.northpole.workshop.children;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@DataJdbcTest
@Import(ChildService.class)
class ChildServiceTests {

	@Autowired
	ChildService children;

	@Test
	void listIsInAlphabeticalOrder() {
		assertThat(this.children.all()).extracting(Child::name)
			.startsWith("Ada Lovelace", "Grace Hopper")
			.endsWith("Tommy Tinkerton");
	}

	@Test
	void countsTheNiceAndTheNaughty() {
		assertThat(this.children.count(Standing.NICE)).isEqualTo(6);
		assertThat(this.children.count(Standing.NAUGHTY)).isEqualTo(2);
	}

}
