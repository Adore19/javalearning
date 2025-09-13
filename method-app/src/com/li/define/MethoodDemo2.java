package com.li.define;

import java.util.Scanner;

public class MethoodDemo2 {
    public static void main(String[] args) {
        // 目标：掌握按照方法解决的实际业务需求不同，设计出合理的方法形式来解决问题。
        // 打印三行"hello world;
        print();

        System.out.println("--------------------------------------------------------------------");

        Scanner sc = new Scanner(System.in);

        System.out.println("请输入您要输入的行数：");
        int a = sc.nextInt();
        print1(a);
    }
    public static void print(){
        System.out.println("hello world");
        System.out.println("hello world");
        System.out.println("hello world");
    }
    public static void print1(int a){
        for (int i = 0; i < a; i++) {
            System.out.println("hello world");
        }
    }
}
