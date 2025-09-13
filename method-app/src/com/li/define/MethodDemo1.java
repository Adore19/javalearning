package com.li.define;

public class MethodDemo1 {
    public static void main(String[] args) {
        // 目标：掌握定义方法的完整格式，搞清楚使用方法的好处。
        int rs = sum(10, 20);
        System.out.println("和是" + rs);
    }
    public static int sum(int a, int b){
        int c = a + b;
        return c;
    }
}
