class BankAccount{
    String accountHolderName;
    int balance;
    int deposit;
    int withdraw;
    void display(){
        System.out.println("account Holder Name: "+accountHolderName);
        System.out.println("balance: "+balance);
        System.out.println("deposit: "+deposit);
        System.out.println("withdraw: "+withdraw);
    }

}
public class code4 {
    public static void main(String[] args) {
        BankAccount bk=new BankAccount();
        bk.accountHolderName="chaitra";
        bk.balance=10000;
        bk.deposit=5000;
        bk.withdraw=3000;
        bk.display();
    }
    
}
