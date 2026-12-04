package org.northpole.workshop.wishes;

import java.util.List;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;

/** Every child's wishlist: what they asked for, by toy. */
@Service
public class Wishlists {

	private final JdbcClient jdbc;

	Wishlists(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	public List<WishlistItem> of(long childId) {
		return this.jdbc.sql("""
				SELECT w.id, t.name, t.category, w.status
				FROM wish w JOIN toy t ON t.id = w.toy_id
				WHERE w.child_id = :childId
				ORDER BY w.id
				""")
			.param("childId", childId)
			.query((rs, row) -> new WishlistItem(rs.getLong(1), rs.getString(2), rs.getString(3),
					WishStatus.valueOf(rs.getString(4))))
			.list();
	}

	public long count() {
		return this.jdbc.sql("SELECT COUNT(*) FROM wish").query(Long.class).single();
	}

}
