package com.li.type;

public class TypeConversionDemo1 {
    public static void main(String[] args) {
        //自动类型转换
        byte a = 127;
        int b = a;
        System.out.println(a);
        System.out.println(b);

        int c = 100;
        double d = c;
        System.out.println(c);
        System.out.println(d);

        char e = 'a';
        int g = e;
        System.out.println(e);
        System.out.println(g);
    }
}
