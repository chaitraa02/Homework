class Rectangle{
    int length;
    int width;
    double area;
    double perimeter;
    void display(){
        System.out.println("length "+length);
        System.out.println("width "+width);
        System.out.println("area "+area);
        System.out.println("perimeter "+perimeter);
    }
}
public class code2 {
    public static void main(String[] args) {
        Rectangle re=new Rectangle();
        re.length=20;
        re.width=15;
        re.area=re.length*re.width;
        re.perimeter=2*(re.length+re.width);
        re.display();
    }
    

}
