package org.northpole.workshop.home;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

/** Days remaining until Christmas Eve (24 December). */
@Service
public class Countdown {

	public String text(LocalDate today) {
		LocalDate christmasEve = LocalDate.of(today.getYear(), 12, 24);
		if (today.isAfter(christmasEve)) {
			christmasEve = christmasEve.plusYears(1);
		}
		long days = ChronoUnit.DAYS.between(today, christmasEve);
		if (days == 0) {
			return "🎄 Ho ho ho — it's Christmas Eve! 🎅";
		}
		return "🎄 " + days + (days == 1 ? " day until Christmas Eve! 🎁" : " days until Christmas Eve! 🎁");
	}

}
