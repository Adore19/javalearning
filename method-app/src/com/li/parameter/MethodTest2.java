package com.li.parameter;

public class MethodTest2 {
    public static void main(String[] args) {
        // 目标：比较两个int数组是否一样。（用方法）
        int a[] = {11, 22, 33, 44, 55};
        int b[] = {11, 22, 33, 44, 55};

        int z = verus(a,b);

        if(z == 1)
            System.out.println("两个数组一样");
        else
            System.out.println("两个数组不一样");
    }
    public static int verus(int arr[], int arr1[]){
//        int a;
//
//        if (arr.length == arr1.length){
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] == arr1[i])
//                    a = 1;
//                else
//                    a = 2;
//                if (a == 2)
//                    break;
//            }
//        }
//        else
//            return 0;
//        return 0;
        if (arr.length != arr1.length){
            return 0;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != arr1[i])
                return 0;
        }
        return 1;
    }
}
