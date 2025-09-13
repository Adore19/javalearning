package com.li.operator;

public class operatorDemo5 {
    public static void main(String[] args) {
        //案例：要求手机尺寸大于6.95，且内存大于等于8.且
        double size = 6;
        int storage = 16;
        boolean rs = size >= 6.95 & storage >=8;
        System.out.println(rs);

        //案例：要求手机要么尺寸大于6.95，要么内存大于等于8.或
        boolean rs2 = size >= 6.95 | storage >=8;
        System.out.println(rs2);

        System.out.println(!false);
        System.out.println(!true);
        System.out.println(!(2 > 1));

        // ^语句
        System.out.println(true ^ true);
        System.out.println(false ^ false);
        System.out.println(true ^ false);

        // && || 短路原则
        int i = 10;
        int j = 20;
//        System.out.println(i > 100 && j++ > 99);
        System.out.println(i > 100 & j++ > 99);
        System.out.println(j);
    }
}
