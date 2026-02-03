class Student{
    private String name;
    private int marks;
    public void steName(String name){
        this.name=name;
    }
    public void setMarks(int marks){
        if(marks>=0 && marks<=100){
            this.marks=marks;
        }
        else{
            System.out.println("invalid marks");
        }
    }
    public int getMarks(){
        return marks;
    }
    public String getName(){
        return name;
    }

}
public class code12 {
    public static void main(String[] args) {
        Student st=new Student();
        st.steName("chaitra");
        st.setMarks(85);
        st.setMarks(90);
        System.out.println("student name: "+st.getName());
        System.out.println("student marks: "+st.getMarks());
    }
    
}
