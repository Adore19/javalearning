package OverLoad;

public class MethodTest2 {
    public static void main(String[] args) {
        // 目标：掌握方法重载的应用场景。（用方法）
        fire();
        fire("米国");
        fire("岛国", 2);
    }
    public static void fire(){
        System.out.println("默认给岛国发射一枚武器~~");
    }
    public static void fire(String str){
        System.out.println("发射了一枚武器给" + str);
    }
    public static void fire(String str,int number){
        System.out.println("发射了" + number + "枚武器给" + str);
    }
}
