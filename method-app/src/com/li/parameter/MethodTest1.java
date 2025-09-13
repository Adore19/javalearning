package com.li.parameter;

public class MethodTest1 {
    public static void main(String[] args) {
        // 目标：输出一个int类型的数组内容，要求输出格式为：[11,22,33,44,55]。（用方法）
        int arr3[] = {11, 22, 33, 44, 55};
        arr(arr3);

    }
    public static void arr(int arr1[]){
        if (arr1 == null){
            System.out.println(arr1);
            return;
        }
       else
        {
            System.out.print("[");
            for (int i = 0; i < arr1.length; i++) {
                System.out.print(i == arr1.length - 1 ? arr1[i] : arr1[i] + ",");
            }
            System.out.println("]");
        }
    }
}

