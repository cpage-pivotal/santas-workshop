package org.northpole.workshop;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
class SantasWorkshopApplicationTests {

	@Autowired
	MockMvcTester mvc;

	@Test
	void homePageShowsTheSeasonFromTheSeedData() {
		assertThat(this.mvc.get().uri("/")).hasStatusOk()
			.bodyText()
			.contains("Welcome to the workshop")
			.contains(">6<")
			.contains(">13<");
	}

	@Test
	void everyPageRenders() {
		assertThat(this.mvc.get().uri("/children")).hasStatusOk().bodyText().contains("Grace Hopper");
		assertThat(this.mvc.get().uri("/children/1")).hasStatusOk().bodyText().contains("Telescope");
		assertThat(this.mvc.get().uri("/toys")).hasStatusOk().bodyText().contains("Rocking horse");
	}

}
