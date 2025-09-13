package com.li.operator;

public class operatorDemo6 {
    public static void main(String[] args) {
        double score = 58.5;
        String rs = score >= 60 ? "成绩及格":"成绩不及格";
        System.out.println(rs);
        System.out.println("-----------------------");

        //找出两个数中较大值并输出
        int a = 9;
        int b = 10;
        int max = a > b ? a : b;
        System.out.println(max);

        //找出三个数较大值并输出
        int i = 1;
        int j = 2;
        int k = 3;
        int temp = i > j ? i : j;
        int max2 = temp > k ? temp : k;
        System.out.println(max2);

        System.out.println("-----------------------");

        System.out.println((10 > 3 || 10 >3) && 1 > 5);
    }
}
