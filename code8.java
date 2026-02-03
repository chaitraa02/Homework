import java.util.Scanner;
class ATM{
    double balance=50000;

    void CheckBalance(){
        System.out.println("Balance= "+balance);
    }
    void deposit(double amount){
        balance=balance + amount;
        System.out.println("Deposited Successfully");
            }
            void withdraw(double amount){
            if(amount<=balance){
                balance=balance - amount;
        System.out.println("please collect your cash");}
        else{
            System.out.println("insufficient balance");
        }
    }
}

    
        public class code8{
            public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
                ATM atm=new ATM();
                int choice;
                while (true) {
                    System.out.println("\n1.check balance");
                    System.out.println("2.deposit");
                    System.out.println("3.withdraw");
                    System.out.println("4 exit");
                    System.out.println("enter your choice");
                    choice=sc.nextInt();
                    switch(choice){
                        case 1:
                        atm.CheckBalance();
                        break;
                        case 2:
                        System.out.println("enter deposit amount:");
                        atm.deposit(sc.nextDouble());
                        break;
                        case 3:
                        System.out.println("enter withdraw amount");
                        atm.withdraw(sc.nextDouble());
                        break;
                        case 4:
                        System.out.println("thank you for using atm");
                        return;
                    
                        default:
                            System.out.println("invalid choice");
                    }

                    
                }
                
            }
        }
            
            

    

