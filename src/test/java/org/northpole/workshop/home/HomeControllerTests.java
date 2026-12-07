package org.northpole.workshop.home;

import org.junit.jupiter.api.Test;
import org.northpole.workshop.children.ChildService;
import org.northpole.workshop.toys.ToyCatalog;
import org.northpole.workshop.wishes.Wishlists;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@WebMvcTest(HomeController.class)
class HomeControllerTests {

	@Autowired
	MockMvcTester mvc;

	@MockitoBean
	ChildService children;

	@MockitoBean
	ToyCatalog toys;

	@MockitoBean
	Wishlists wishlists;

	@MockitoBean
	Countdown countdown;

	@Test
	void homeShowsTheCountdown() {
		given(this.children.count(any())).willReturn(0L);
		given(this.toys.count()).willReturn(0L);
		given(this.wishlists.count()).willReturn(0L);
		given(this.countdown.text(any())).willReturn("It's Christmas Eve!");

		assertThat(this.mvc.get().uri("/")).hasStatusOk()
			.bodyText()
			.contains("It&#39;s Christmas Eve!");
	}

}
