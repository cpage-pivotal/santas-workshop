package org.northpole.workshop.wishes;

/** One line of a child's wishlist: the toy they asked for and where it stands. */
public record WishlistItem(long wishId, String toy, String category, WishStatus status) {

}
