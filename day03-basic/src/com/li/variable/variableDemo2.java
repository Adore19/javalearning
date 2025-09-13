package com.li.variable;

public class variableDemo2 {
    public static void main(String[] args) {
        byte a = 127;
//        byte b = 128; //越界了

        short s = 12345;
//        short k = 153421;  越界了

        // 如果希望随便写一个数字是long类型的，需要在数字后面加上L或者l
//      long b = 12315411313; 就是错的，因为默认是int型
        long b = 12315411313l; //此时就是正确的

        // 如果希望随便写一个数字是float类型的，需要在数字后面加上F或者f
//      float c = 3.14131; 此时就是错的,因为默认是double型
        float c = 3.14131f;

        double d = 3.14131;

        char ch = '1';
        char ch2 = '你';

        boolean flag = true;
        boolean flag2 = false;

        //String是字符串类型
        String name = "张三";
        System.out.println(name);
        System.out.println(a);
        System.out.println(s);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(ch);
        System.out.println(ch2);
        System.out.println(flag);
        System.out.println(flag2);
    }
}
