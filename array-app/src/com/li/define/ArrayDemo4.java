package com.li.define;

public class ArrayDemo4 {
    public static void main(String[] args) {
        // 目标：动态初始化数组
        int arr[] = new int[3];
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);

        arr[0] = 12;
        arr[1] = 24;
        arr[2] = 36;

        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);

        System.out.println("--------------------------");

        char arr2[] = new char[3];
        System.out.println((int)arr2[0]);
        System.out.println((int)arr2[1]);
        System.out.println((int)arr2[2]);

        System.out.println("--------------------------");

        double arr3[] = new double[100];
        System.out.println(arr3[99]);

        System.out.println("--------------------------");

        boolean arr4[] = new boolean[100];
        System.out.println(arr4[79]);
        System.out.println(arr4[98]);
        System.out.println(arr4[99]);

        System.out.println("--------------------------");

        String arr5[] = new String[100];
        System.out.println(arr5[0]);
        System.out.println(arr5[99]);
    }
}
