package com.li.define;

import java.util.Scanner;

public class MethodTest1 {
    public static void main(String[] args) {
        // 目标：求1-n的和（用方法实现）
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入n的值：");
        int a = sc.nextInt();

        int num = sum(a);
        System.out.println("1+..." + a + "的值为：" + num);
    }
    public static int sum(int n){
        int sum1 = 0;
        for (int i = 1; i <= n ; i++) {
            sum1 = sum1 + i;
        }
        return sum1;
    }
}
