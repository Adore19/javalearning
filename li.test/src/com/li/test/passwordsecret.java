package com.li.test;

import java.util.Scanner;

public class passwordsecret {
    // 目标：某系统的数字密码是一个四位数，如1983，需要加密再传输，加密规则是：对密码中的每位数都加5，再对10求余，最后将所有数字顺序反转，得到一串加密后的新数。
    public static void main(String[] args) {
        int arr[] = new int[4];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个数：");
            int number = sc.nextInt();
            if (number < 0 && number > 9)
                System.out.println("您输入的数字有误");
            else{
                arr[i] = number;
            }
        }
        secret(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void secret(int arr[])
    {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (arr[i] + 5) % 10;
        }
        int temp = arr[3];
        arr[3] = arr[0];
        arr[0] = temp;

        int temp1 = arr[1];
        arr[1] = arr[2];
        arr[2] = temp1;
    }
}
