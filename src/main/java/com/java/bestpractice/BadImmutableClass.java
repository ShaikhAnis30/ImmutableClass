package com.java.bestpractice;

import java.util.List;

final class BadImmutableClass {

    private final String name;
    private final int age;
    private final List<Box> list;

    BadImmutableClass(String name, int age, List<Box> list) {
        this.name = name;
        this.age = age;
        this.list = list;
    }

    //do not provide setters

    //only provide getters
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    //here the List itself is mutable, and hence same instance can be modified
    public List<Box> getList() {
        return this.list;
    }

    @Override
    public String toString() {
        return "{ name: " + name + ", " + "age: " + age + ", " + "list: " + list + " }";
    }
}
