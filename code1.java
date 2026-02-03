class Student{
    String name;
    int age;
    int marks;
    void display(){
        System.out.println("name " + name);
        System.out.println("age " + age);
        System.out.println("marks " + marks);
    
    }    
}
public class code1 {
    public static void main(String[] args) {
        Student st=new Student();
        st.name="chaitra";
        st.age=20;
        st.marks=89;
        st.display();
    }
    
}
