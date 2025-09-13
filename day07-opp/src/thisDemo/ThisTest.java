package thisDemo;

public class ThisTest {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1);
        s1.printthis();

        System.out.println("---------------------------");

        Student s2 = new Student();
        System.out.println(s2);
        s2.printthis();

        System.out.println("---------------------------");

        Student s3 = new Student();
        s3.score = 700;
        s3.printPass(250);
    }
}
