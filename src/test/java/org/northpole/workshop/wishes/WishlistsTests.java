package org.northpole.workshop.wishes;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@DataJdbcTest
@Import(Wishlists.class)
class WishlistsTests {

	@Autowired
	Wishlists wishlists;

	@Test
	void wishlistNamesEachToyAndItsStatus() {
		assertThat(this.wishlists.of(1L)).containsExactly(
				new WishlistItem(1L, "Telescope", "Science", WishStatus.REQUESTED),
				new WishlistItem(2L, "Robot kit", "Electronics", WishStatus.PACKED));
	}

	@Test
	void countsEveryWish() {
		assertThat(this.wishlists.count()).isEqualTo(13);
	}

}
