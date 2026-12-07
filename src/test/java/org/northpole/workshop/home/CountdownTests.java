package org.northpole.workshop.home;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CountdownTests {

	private final Countdown countdown = new Countdown();

	@Test
	void countsDownToThisYearsChristmasEve() {
		assertThat(this.countdown.text(LocalDate.of(2026, 11, 14)))
			.isEqualTo("🎄 40 days until Christmas Eve! 🎁");
	}

	@Test
	void showsItIsChristmasEveOnChristmasEve() {
		assertThat(this.countdown.text(LocalDate.of(2026, 12, 24)))
			.isEqualTo("🎄 Ho ho ho — it's Christmas Eve! 🎅");
	}

	@Test
	void countsDownToNextYearsChristmasEveAfterChristmasEve() {
		assertThat(this.countdown.text(LocalDate.of(2026, 12, 25)))
			.isEqualTo("🎄 364 days until Christmas Eve! 🎁");
	}

	@Test
	void countsDownFromNewYearsEve() {
		assertThat(this.countdown.text(LocalDate.of(2026, 12, 31)))
			.isEqualTo("🎄 358 days until Christmas Eve! 🎁");
	}

	@Test
	void usesSingularForOneDay() {
		assertThat(this.countdown.text(LocalDate.of(2026, 12, 23)))
			.isEqualTo("🎄 1 day until Christmas Eve! 🎁");
	}

}
