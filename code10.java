class College{
    String collegeName;
    String location;
    void display(){
        System.out.println("college name: "+collegeName);
        System.out.println("loaction: "+location);
    }
}
public class code10 {
    public static void main(String[] args) {
        College cg1=new College();
        cg1.collegeName="Unity Pre University College";
        College cg2=new College();
        cg1.location="Nanjangud";
        cg2.collegeName="Citizen PU College";
        cg2.location="Ooty road Nanjangud";
        College cg3=new College();
        cg3.collegeName="JSS College of Arts Commerce and Science";
        cg3.location="Devirammanahalli Nanjangud";
        cg1.display();
        cg2.display();
        cg3.display();
    }
    

}
