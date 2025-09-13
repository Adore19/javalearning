package com.li.variable;

public class variable {
    public static void main(String[] args) {
        // 目标：认识变量，掌握使用变量的好处，变量的特点，应用场景
        // 1.定义一个整形变量记住一个整数
        int age = 23;
        System.out.println(age);

        // 2.记住一个人的成绩
        double score=95.5;
        System.out.println(score);
        System.out.println("--------------------------");

        // 3.使用变量的好处，便于扩展和维护。
        int number = 888;
        //int number = 666;
        System.out.println(number);
        System.out.println(number);
        System.out.println(number);
        System.out.println(number);
        System.out.println(number);

        // 4.变量的特点：里面装的数据都可以被替换。
        int age2 = 18;
        System.out.println(age2);
        age2 = 19;
        System.out.println(age2);
        age2 = age2 + 1;
        System.out.println(age2);

        // 5.需求：钱包里有9.5元，收到了10元红包，又发出去5元红包，请输出各阶段钱包的情况。
        double money = 9.5;
        System.out.println(money);
        money = money + 10;
        System.out.println(money);
        money = money - 5;
        System.out.println(money);
    }
}
