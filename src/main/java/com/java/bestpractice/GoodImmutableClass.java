package com.java.bestpractice;

import java.util.ArrayList;
import java.util.List;

final class GoodImmutableClass {

    private final String name;
    private final int age;
    private final List<Box> list;

    GoodImmutableClass(String name, int age, List<Box> list) {
        this.name = name;
        this.age = age;
        this.list = new ArrayList<>(list);
    }

    //do not provide setters

    //only provide getters
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    //here now we have provided new ArrayList instead of same parent List
    public List<Box> getList() {
        return new ArrayList<>(this.list);
    }

    @Override
    public String toString() {
        return "{ name: " + name + ", " + "age: " + age + ", " + "list: " + list + " }";
    }

}
