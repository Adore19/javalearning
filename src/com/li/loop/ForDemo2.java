package com.li.loop;

public class ForDemo2 {
    public static void main(String[] args) {
        //用for循环批量产生数据
//        for (int i = 1; i <= 100; i++) {
//            System.out.println(i);
//        }
//        //求1-5的数据和
//        int j = 0;
//        for (int i = 1; i <=5; i++) {
//            j = j + i;
//        }
//        System.out.println(j);
        //求1-100的奇数和
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if(i % 2 == 1){
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
