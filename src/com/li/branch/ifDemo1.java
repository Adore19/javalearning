package com.li.branch;

public class ifDemo1 {
    public static void main(String[] args) {
        //测量用户体温，超过37度就报警
        double t = 36.5;
        if (t > 37){
            System.out.println("体温异常");
        }

        //余额99元，发90元红包，看看钱够不够
        double money = 99;
        if (money > 90){
            System.out.println("发红包成功了");
        }
        else{
            System.out.println("余额不足");
        }

        //绩效系统,[0,60) D  [60,80) C [80.90) B [90,100] A
        int score = 108;
        if (score >= 90 && score <= 100){
            System.out.println('A');
        }
        else if (score >= 80 && score <90){
            System.out.println('B');
        }
        else if (score >= 60 && score <80){
            System.out.println('B');
        }
        else if (score >= 0 && score <60){
            System.out.println('B');
        }
        else{
            System.out.println("您录入的成绩有毛病");
        }
    }
}
