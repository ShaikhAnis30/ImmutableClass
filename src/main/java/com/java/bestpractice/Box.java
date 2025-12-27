package com.java.bestpractice;

class Box {

    private int width;
    private int height;

    Box(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public String toString() {
        return "{ width: " + width + ", height: " + height + " }";
    }

}
