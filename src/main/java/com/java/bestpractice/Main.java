package com.java.bestpractice;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Box> boxes = new ArrayList<>();
        boxes.add(new Box(10, 20));
        BadImmutableClass badImmutableClass = new BadImmutableClass("Anis", 24, boxes);
        System.out.println(badImmutableClass);


        boxes.clear();//list is modified here, so the Object will change
        System.out.println(badImmutableClass);

        badImmutableClass.getList().add(new Box(22, 44));
        System.out.println(badImmutableClass);

        //O/P :
        // { name: Anis, age: 24, list: [{ width: 10, height: 20 }] }
        //{ name: Anis, age: 24, list: [] }
        //{ name: Anis, age: 24, list: [{ width: 22, height: 44 }] }

        System.out.println("----------------------------------------------------" +
                "------------------------------------------------------------------");

        List<Box> boxList = new ArrayList<>();
        boxList.add(new Box(11, 22));
        GoodImmutableClass goodImmutableClass = new GoodImmutableClass("Anis", 24, boxList);
        System.out.println(goodImmutableClass);

        boxList.clear();
        System.out.println(goodImmutableClass);

        goodImmutableClass.getList().add(new Box(33, 55));
        System.out.println(goodImmutableClass);

        //O/P : Consistent List
        // { name: Anis, age: 24, list: [{ width: 11, height: 22 }] }
        //{ name: Anis, age: 24, list: [{ width: 11, height: 22 }] }
        //{ name: Anis, age: 24, list: [{ width: 11, height: 22 }] }

        ///Conclusion : Handle mutable objects in the class,
        ///by providing new reference

    }
}