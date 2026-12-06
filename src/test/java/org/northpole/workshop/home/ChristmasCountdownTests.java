package org.northpole.workshop.home;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ChristmasCountdownTests {

	@Test
	void christmasEve() {
		assertThat(ChristmasCountdown.text(LocalDate.of(2026, 12, 24))).isEqualTo("🎄 It's Christmas Eve!");
	}

	@Test
	void dayAfterChristmasEveCountsToNextYear() {
		assertThat(ChristmasCountdown.text(LocalDate.of(2026, 12, 25))).isEqualTo("🎄 364 days until Christmas Eve");
	}

	@Test
	void lateDecemberCountsToNextYear() {
		assertThat(ChristmasCountdown.text(LocalDate.of(2026, 12, 31))).isEqualTo("🎄 358 days until Christmas Eve");
	}

	@Test
	void daysBeforeChristmasEve() {
		assertThat(ChristmasCountdown.text(LocalDate.of(2026, 12, 5))).isEqualTo("🎄 19 days until Christmas Eve");
	}

}
