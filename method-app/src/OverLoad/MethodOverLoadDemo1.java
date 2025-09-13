package OverLoad;

public class MethodOverLoadDemo1 {
    public static void main(String[] args) {
        // 目标：认识方法重载并掌握其应用场景。
        test();
    }
    public static void test(){
        System.out.println("============");
    }
    public static void test(int a){
        System.out.println("------------");
    }
    void test(double a){

    }

    int test(int a, int b){

    }
}
