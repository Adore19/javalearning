package com.li.test;

import java.util.Scanner;

public class Score {
    public static void main(String[] args) {
        // 目标：在唱歌比赛中，可能有多个评委要给选手打分，分数是[0-100]之间的整数。选手最后得分为：去掉最高分、最低分剩余分数的平均分，请编写程序能够录入多名评委的分数，并算出选手的最终得分。
        System.out.println(score(6));
    }
    public static double score(int number){
        int member[] = new int[number];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < member.length; i++) {
            System.out.println("请输入" + (i + 1) + "个评委的分数：");

            member[i] = sc.nextInt();
        }

        int sum = 0;
        int max = member[0];
        int min = member[0];

        for (int i = 0; i < member.length; i++) {
            sum += member[i];
            int figure = member[i];
            if (max < figure){
                max = figure;
            }
            if (min >figure){
                min = figure;
            }
        }
        double ave = 1.0 *(sum - max - min) / (number - 2);

        return ave;
    }
}
