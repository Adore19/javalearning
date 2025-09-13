package com.li.loop;

public class LoopNestDemo7 {
    // 学习循环嵌套
    // 场景：假如我有老婆，我犯错了，老婆罚我说：3天，每天5句我爱你。
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
                for (int j = 1; j <= 5; j++){
                    System.out.println("我爱你" + i);
                }
        }
//    打印：
//        ****
//        ****
//        ****
        for (int m = 1; m <= 3; m++){
            for (int n = 1; n <= 4; n++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
