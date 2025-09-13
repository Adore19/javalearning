package com.li.operator;

public class operatorDemo1 {
    public static void main(String[] args) {
        //掌握算术运算符的使用
        int a = 10;
        int b = 20;
        double c = 1.5;
        System.out.println(a + b);
        System.out.println(a * b);
        System.out.println(a - b);
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println(a % c);

        //能算则算不能算则连接到一起
        int d = 5;
        System.out.println("abc" + d);
        System.out.println("我的年纪是" + 22 + "岁");

        int a2 = 5;
        System.out.println("itli" + a2 + 'a');//itli5a
        System.out.println(a2 + 'a' + "itli");
    }
}
