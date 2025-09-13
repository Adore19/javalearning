package com.li.operator;

public class operatorDemo2 {
    public static void main(String[] args) {
        //自增自减
        int a = 10;
        a++;
        System.out.println(a);

        System.out.println("--------------------");

        int i = 10;
        int rs = ++i;
        System.out.println(i);
        System.out.println(rs);

        int j = 10;
        int rs2 = j++;
        System.out.println(j);
        System.out.println(rs2);
    }
}
