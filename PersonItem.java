package com.example.camnorths;

public class PersonItem {

    private String name;       // Name of the person/event/governor
    private int imageRes;      // Drawable resource ID for the image
    private boolean isBookmarked; // Bookmark state

    // Constructor
    public PersonItem(String name, int imageRes) {
        this.name = name;
        this.imageRes = imageRes;
        this.isBookmarked = false; // default: not bookmarked
    }

    // Getters
    public String getName() { return name; }
    public int getImageRes() { return imageRes; }
    public boolean isBookmarked() { return isBookmarked; }

    // Setter for bookmark
    public void setBookmarked(boolean bookmarked) { this.isBookmarked = bookmarked; }
}
