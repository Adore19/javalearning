package com.li.define;

import java.util.Scanner;

public class MethodTest2 {
    public static void main(String[] args) {
        // 目标：判断一个数是整数还是奇数并把结果输出。（用方法）
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一位数字：");
        int b = sc.nextInt();

        int c = check(b);

        if (c % 2 == 0)
            System.out.println("这位数是偶数");
        else
            System.out.println("这位数是奇数");
    }
    public static int check(int a){
        if (a % 2 == 0){
            return 2;
        }
        else
            return 1;
    }
}
