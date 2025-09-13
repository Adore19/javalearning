package com.li.Demo;

public class Test2 {
    public static void main(String[] args) {
        // 目标：数组的反转
        // 把[10, 20, 30, 40, 50]反转成[50, 40, 30, 20, 10]
        int arr[] = {10, 20, 30, 40, 50};
        int arr1[] = new int[5];
        int j = 0;

        for (int i = arr.length-1; i >=0 ; i--) {
            arr1[j++] = arr[i];
        }

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + ",");
        }

        System.out.println("------------------------------------------------------");

        int arr2[] = {10, 20, 30, 40, 50};
        for (int i = 0,z = arr2.length-1; i < z; i++,z--) {
            int temp = 0;
            temp = arr2[i];
            arr2[i] = arr2[z];
            arr2[z] = temp;
        }

        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
