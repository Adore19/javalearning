package com.li.Demo;

public class Test1 {
    public static void main(String[] args) {
        // 目标：掌握数组元素求最值
        int arr[] = {15, 9000, 10000, 20000, 9500, -5};
        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i])
                max = arr[i];
            if (min > arr[i])
                min = arr[i];
        }
        System.out.println(max);
        System.out.println(min);
    }
}
