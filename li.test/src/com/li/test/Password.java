package com.li.test;

import java.util.Random;

public class Password {
    // 目标：开发一个程序，可以生成指定位数的验证码，每位可以是数字、大小写字母。
    public static void main(String[] args) {
        System.out.println(yanzhenma(5));
    }
    public static String yanzhenma(int n){
        String password = "";
        for (int i = 0; i < n; i++) {
            Random rd = new Random();
            int number = rd.nextInt(3);
            switch (number){
                case 0:
                    password += rd.nextInt(10);
                    break;
                case 1:
                    password += (char)(rd.nextInt(26) + 65);
                    break;
                case 2:
                    password += (char)(rd.nextInt(26) + 97);
                    break;
            }
        }
        return password;
    }
}
