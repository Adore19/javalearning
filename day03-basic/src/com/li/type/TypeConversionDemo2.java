package com.li.type;

public class TypeConversionDemo2 {
    public static void main(String[] args) {
        //表达式自动类型转换
        byte a = 23;
        int b = 10;
        long c= 22;
        long rs = a + b + c;
        System.out.println(rs);
        double rs2 = a + b + 1.0;
        System.out.println(rs2);

        byte i = 1;
        short j = 2;
        int rs3 = i + j;
        System.out.println(rs3);
    }
}
