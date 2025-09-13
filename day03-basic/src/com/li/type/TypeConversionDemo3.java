package com.li.type;

public class TypeConversionDemo3 {
    public static void main(String[] args) {
        int a = 20;
        byte b = (byte) a;
        System.out.println(a);
        System.out.println(b);

        //超出范围
        int i = 1500;
        byte j = (byte) i;
        System.out.println(j);

        double c = 12.35;
        int d = (int) c;
        System.out.println(c);
        System.out.println(d);
    }
}
