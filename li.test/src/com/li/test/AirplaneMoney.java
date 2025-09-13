package com.li.test;

import java.util.Scanner;

public class AirplaneMoney {
    // 目标：用户购买机票时，机票原价会按照淡季、旺季，头等舱还是经济舱进行相应的优惠，优惠方案如下：5-10月为旺季，头等舱为9折，经济舱为8.5折；11-4月为淡季，头等舱为7折，经济舱为6.5折，请开发程序计算出用户当前机票的优惠价。
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入您要出行的月份：");
//        int month = sc.nextInt();
//        System.out.println("请输入票价：");
//        double money = sc.nextDouble();
//
//        if (month >= 5 && month <= 10){
//            wangji(money);
//        }
//        else if (month >=11 && month <= 12 || month >= 1 &&month <= 4){
//            danji(money);
//        }
//        else
//            System.out.println("您输入的月份有误");
//    }
//    public static void wangji(double money)
//    {
//        System.out.println("头等舱票价为：" + money * 0.9);
//        System.out.println("经济舱票价为：" + money * 0.85);
//    }
//    public static void danji(double money)
//    {
//        System.out.println("头等舱票价为：" + money * 0.7);
//        System.out.println("经济舱票价为：" + money * 0.65);

        double money = calculate(5,1000,"头等舱");
        System.out.println("票价为:" + money);
    }

    public static double calculate(int month, double price, String type) {
        if (month >= 5 && month <= 10) {
            switch (type) {
                case "头等舱":
                    price *= 0.9;
                    break;
                case "经济舱":
                    price *= 0.85;
                    break;
            }
        } else {
            switch (type) {
                case "头等舱":
                    price *= 0.7;
                    break;
                case "经济舱":
                    price *= 0.65;
                    break;
            }
        }
        return price;
    }
}