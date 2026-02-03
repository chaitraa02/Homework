class Book{
    String title;
    String author;
    int price;
    void display(){
        System.out.println("Title of the book: "+title);
        System.out.println("Author of the Book: "+author);
        System.out.println("Price of the Book: "+price);
    }

    
}
public class code7 {
    public static void main(String[] args) {
        Book bk1=new Book();
        bk1.title="Animal farm";
        bk1.author="George Orwell";
        bk1.price=2450;
        Book bk2=new Book();
        bk2.title="The Time Machine";
        bk2.author="Charles";
        bk2.price=1500;
        Book bk3=new Book();
        bk3.title="gitanjili";
        bk3.author="Rabindra Nath Tagor";
        bk3.price=3999;
        bk1.display();
        bk2.display();
        bk3.display();
    }
    
}
