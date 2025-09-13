package thisDemo;

public class Student {
    public void printthis(){
        System.out.println(this);
    }

    double score;
    public void printPass(double score){
        if (this.score > score){
            System.out.println("恭喜您，成功考入了哈佛大学了~");
        }
        else
            System.out.println("落选了~~");
    }
}
