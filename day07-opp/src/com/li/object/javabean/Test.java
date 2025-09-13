package com.li.object.javabean;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("小美");
        s1.setScore(99);
        System.out.println(s1.getName());
        System.out.println(s1.getScore());
    }
}
