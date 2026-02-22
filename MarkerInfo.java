package com.example.camnorths;

public class MarkerInfo {
    public String[] titles;
    public int[] mapImages;
    public int[][] infoImages;
    public String[] descriptions;

    public MarkerInfo(String[] titles, int[] mapImages, int[][] infoImages, String[] descriptions) {
        this.titles = titles;
        this.mapImages = mapImages;
        this.infoImages = infoImages;
        this.descriptions = descriptions;
    }
}
