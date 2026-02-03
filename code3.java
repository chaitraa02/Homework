class Car{
    String brand;
    String model;
    String price;
    void displaydetails(){
        System.out.println("brand: "+brand);
        System.out.println("model: "+model);
        System.out.println("price: "+price);

    }
}
public class code3 {
    public static void main(String[] args) {
        Car cr=new Car();
        cr.brand="landrover defender";
        cr.model="BS4";
        cr.price="1.39 cr";
        cr.displaydetails();
    }
    
}
