package com.li.memory;

public class ArrayDemo2 {
    public static void main(String[] args) {
        // 目标：认识多个变量指向同一个数组对象的形式，并掌握其注意事项。
        int arr[] = {12, 24, 36};

        int arr2[] = arr;

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
        arr2[1] = 99;
        System.out.println(arr[1]);

        // 注意：若arr[2] = null;可以输出但是去访问数据或长度则会异常。

//        arr2 = null;
//        System.out.println(arr2[0]);
//
//        System.out.println(arr2.length);
    }
}
