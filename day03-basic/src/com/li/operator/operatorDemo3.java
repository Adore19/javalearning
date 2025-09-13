package com.li.operator;

public class operatorDemo3 {
    public static void main(String[] args) {
        //扩展运算符
        double a = 9.5;
        double b = 520;
        a += b;   // a = (double)(a+b)强制转换成a的数据类型
        System.out.println(a);

        double i = 600;
        double j = 520;
        i -= j;
        System.out.println(i);

        int m = 10;
        double n = 5.21;
        m *= n;
        System.out.println(m);

        System.out.println("-----------------");

        byte x = 30;
        byte y = 10;
        x += y;
        x = (byte)(x + y);
        System.out.println(x);
    }
}
