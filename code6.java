class Circle{
    double r;
    double area;
    void calculateArea(){
        area=3.14*r*r;
    }
    void display(){
        System.out.println("radius: "+r);
        System.out.println("area: "+area);
    }
}
public class code6 {
    public static void main(String[] args) {
        Circle cr=new Circle();
        cr.r=20;
        cr.calculateArea();
        cr.display();

    }
    
}
