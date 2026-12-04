package org.northpole.workshop.children;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.northpole.workshop.wishes.WishStatus;
import org.northpole.workshop.wishes.WishlistItem;
import org.northpole.workshop.wishes.Wishlists;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@WebMvcTest(ChildrenController.class)
class ChildrenControllerTests {

	@Autowired
	MockMvcTester mvc;

	@MockitoBean
	ChildService children;

	@MockitoBean
	Wishlists wishlists;

	@Test
	void listShowsEveryChildWithTheirStanding() {
		given(this.children.all()).willReturn(List.of(new Child(1L, "Ada Lovelace", "London", Standing.NICE),
				new Child(2L, "Pip Mischief", "Dublin", Standing.NAUGHTY)));

		assertThat(this.mvc.get().uri("/children")).hasStatusOk()
			.bodyText()
			.contains("Ada Lovelace", "London", "Nice")
			.contains("Pip Mischief", "Dublin", "Naughty");
	}

	@Test
	void detailShowsTheChildsWishlist() {
		given(this.children.find(1L)).willReturn(Optional.of(new Child(1L, "Ada Lovelace", "London", Standing.NICE)));
		given(this.wishlists.of(1L))
			.willReturn(List.of(new WishlistItem(10L, "Telescope", "Science", WishStatus.PACKED)));

		assertThat(this.mvc.get().uri("/children/1")).hasStatusOk()
			.bodyText()
			.contains("Ada Lovelace", "Telescope", "Packed");
	}

	@Test
	void detailOfAnUnknownChildIsNotFound() {
		given(this.children.find(99L)).willReturn(Optional.empty());

		assertThat(this.mvc.get().uri("/children/99")).hasStatus4xxClientError();
	}

}
