package com.li.define;

public class ArrayDemo2 {
    // 数组的访问
    public static void main(String[] args) {
        int arr[] = {12,24,36};
        // 1.访问数组的全部数据

        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
//        System.out.println(arr[3]); （访问越界）

        // 2.修改数组中的数据呢
        arr[0] = 66;
        arr[2] = 100;
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);

        // 3.访问数组的元素个数：数组名.length
        System.out.println(arr.length);

        // 4.数组的最大索引：数组名.length -1 （必须里面有数据，不能是arr[]={};，里面没有数据）

        // 5.如何遍历数组中的数据
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }


}
    