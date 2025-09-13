package com.li.random;

import java.util.Random;

public class RandomDemo1 {
    public static void main(String[] args) {
        // 目标：掌握使用Random生成随机的数字
        // 1.导包(已经导入完成跳过此步(输入Random回车自动导入包))
        // 2.创建一个Random对象，用于生成随机的数字
        Random r = new Random();
        // 3.调用Random提供的功能：nextInt产生随机数
        for (int i = 1; i <= 30; i++) {
            int data = r.nextInt(10);// 0 - 9
            System.out.println(data);
        }
        System.out.println("---------------------");
        // 生成：1 - 10之间的随机的数字
        for (int i = 0; i <= 30; i++) {
            int data2 = r.nextInt(10) + 1;
            System.out.println(data2);
        }
    }
}
