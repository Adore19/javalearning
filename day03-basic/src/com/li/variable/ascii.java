package com.li.variable;

public class ascii {
    public static void main(String[] args) {
        System.out.println('a' + 1);
        System.out.println('A' + 1);
        System.out.println('0' + 1);

        // 二进制 八进制 十六进制在程序中的写法
        int a = 0b01100001;
        System.out.println(a);

        int a2 = 0141;//0开头的数据当作八进制看待
        System.out.println(a2);

        int a3 = 0xFA;
        System.out.println(a3);
    }
}
