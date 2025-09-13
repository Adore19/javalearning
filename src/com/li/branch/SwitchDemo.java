package com.li.branch;

public class SwitchDemo {
    public static void main(String[] args) {
        String week = "周三";
        switch (week) {
            case "周一":
                System.out.println("埋头苦干，解决bug");
                break;
            case "周二":
                System.out.println("请大牛程序员帮忙");
                break;
            case "周三":
                System.out.println("9");
                break;
            case "周四":
                System.out.println("8");
                break;
            case "周五":
                System.out.println("7");
                break;
            case "周六":
                System.out.println("6");
                break;
            default:
                System.out.println("主动新来的女程序员解决bug");
        }
    }
}
