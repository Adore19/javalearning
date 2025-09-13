package com.li.loop;

public class BreakAndContinueDemo8 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("我爱你" + i);
            if (i == 3){
                break;
            }
        }
        for (int i = 1; i <= 5; i++) {
            if (i == 3){
                continue;
            }
            System.out.println("洗碗" + i);
        }
    }
}
