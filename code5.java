class Employee{
    String name;
    double basicSalary;
    double ha;
    double da;
    double grossSalary;
    void calculateGrossSalary(){
    
    ha=basicSalary*0.20;
    da=basicSalary*0.10;
    grossSalary=basicSalary + ha + da;}
    void display(){
         System.out.println("name: "+name);
        System.out.println("basicSalary: "+basicSalary);
        System.out.println("home allowance:"+ha);
        System.out.println("dearallowance: "+da);}

}
public class code5 {
    public static void main(String[] args) {
        Employee em=new Employee();
        em.name="srinivas";
        em.basicSalary=25000;
        em.calculateGrossSalary();
        em.display();

    }
    
}
