package com.li.define;

import java.util.Scanner;

public class ArrayTest5 {
    public static void main(String[] args) {
        // 案例：可以录入6位评委的打分，录入完毕后立即输出平均分做为选手得分。
        double arr[] = new double[6];

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("您是第" + (i+1) + "个评委，请您输入您的评分：");
            double score = sc.nextDouble();
            arr[i] = score;
        }
        double scores = 0;
        for (int i = 0; i < arr.length; i++) {
            scores += arr[i];
        }
        System.out.println("选手最终的得分是：" + scores / arr.length);

    }
}
