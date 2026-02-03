 class BankAccount{
    private double balance;
    public void deposit(double amount){
        if(amount>0){
            balance=balance + amount;
            System.out.println("deposited: "+amount);
        }
        else{
            System.out.println("deposit amount must be greater than 0");
        }
    }

         public void withdraw(double amount){
            if(amount>0 && amount<=balance){
                balance=balance - amount;
                System.out.println("withdrawn: "+amount);
            }
            else{
                System.out.println("insufficient balance:");
            }
        }
        public double getBalance(){
            return balance;
        }
    }

public class code11 {
    public static void main(String[] args) {
        BankAccount ba=new BankAccount();
        ba.deposit(5000);
        ba.withdraw(20000);
        ba.withdraw(4000);
        System.out.println("current Balance:"+ba.getBalance());
    }
    
}
