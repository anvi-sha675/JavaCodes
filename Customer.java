class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
    }
    public double getBalance(){
        return balance;
    }
    public void depositMoney(double amount){
        if(amount<=0){
            System.out.println("Deposit amount cannot be negative or zero");
        }else{
            balance+=amount;
        }
    }
    public double withdrawMoney(double amount){
        if(amount<=0){
            System.out.println("Withdraw amount cannot be negative or zero");
        }else if(amount>balance){
            System.out.println("Insufficient funds");
        }else if(balance>=amount){
            balance-=amount;
        }else{
            amount=balance;
            balance=0;
        }
        return balance;
    }
}
public class Customer{
    public static void main(String[] args) {
        BankAccount acc=new BankAccount("12345", "John Doe");
        acc.depositMoney(1000);
        System.out.println("Balance after deposit: " + acc.getBalance());
        acc.withdrawMoney(500);
        System.out.println("Balance after withdrawal: " + acc.getBalance());
        acc.depositMoney(-100);
        System.out.println("Balance after deposit: " + acc.getBalance());
        acc.withdrawMoney(2000);
        System.out.println("Balance after withdrawal: " + acc.getBalance());
    }
}
