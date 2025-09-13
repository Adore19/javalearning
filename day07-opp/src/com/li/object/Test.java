package com.li.object;

public class Test {
    // 目标：面向对象编程快速入门。
    // 1.创建一个学生对象，封装小美的数据
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "小美";
        s1.chinese = 100;
        s1.math = 100;
        s1.printTotalScore();
        s1.printAverageScore();

        Student s2 = new Student();
        s2.name = "小李";
        s2.chinese = 60;
        s2.math = 100;
        s2.printTotalScore();
        s2.printAverageScore();
    }
}
