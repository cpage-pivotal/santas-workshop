package org.northpole.workshop.home;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Countdown text shown on the home page. */
final class ChristmasCountdown {

	private ChristmasCountdown() {
	}

	static String text(LocalDate today) {
		LocalDate christmasEve = LocalDate.of(today.getYear(), 12, 24);
		if (today.isEqual(christmasEve)) {
			return "🎄 It's Christmas Eve!";
		}
		if (today.isAfter(christmasEve)) {
			christmasEve = christmasEve.plusYears(1);
		}
		long days = ChronoUnit.DAYS.between(today, christmasEve);
		return "🎄 " + days + " days until Christmas Eve";
	}

}
