package com.li.random;

import java.util.Random;
import java.util.Scanner;

public class RandomText2 {
    public static void main(String[] args) {
        // 产生一个 1 - 100 的随机的数字，作为中奖号码
        Random r = new Random();
        int data = r.nextInt(100) + 1;

        // 定义一个死循环，让用户不断猜测数字
        Scanner sc = new Scanner(System.in);
        while ( true ){
            System.out.println("请输入您猜测的数字：");
            int data2 = sc.nextInt();
            if ( data2 > data ){
                System.out.println("您猜测的数字过大");
            }
            else if ( data2 < data){
                System.out.println("您猜测的数字过小");
            }
            else{
                System.out.println("恭喜您，猜测成功了，可以买单了");
                break;
            }
        }
    }
}
