public class BankAccount {

    int accountNumber;
    String holderName;
    double balance;
    BankAccount(int accountNumber , String holderName, double balance )
    {
        this.accountNumber = accountNumber;
        this.holderName=holderName;
        this.balance=balance;
    }

    void deposit(double amount)
    {
        balance = balance + amount;
        System.out.println(amount +  " deposited Successfully !!!!!! ");
    }

    void withdraw(double amount)
    {
        if(balance >= amount)
        {
            balance = balance - amount;
            System.out.println(amount + " withdraw Successfully !!!!!! ");
            System.out.println("The Balance After Withdrawing : " + balance);
        }
        else
        {
            System.out.println(" Insufficient Balance !!!! ");
        }
    }

    void displayBalance()
    {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name : " + holderName);
        System.out.println("Balance : " + balance);
    }
    public static void main(String[] args)
    {

        BankAccount b1 = new BankAccount(101, "Fazil", 10000);


        System.out.println("First Address !");
        b1.deposit(2000);
        b1.withdraw(3500);
        b1.displayBalance();
    }
}
