public class Bank {
    private int Balance;

    public void Deposit(int amount) {
        if(amount > 0) {
            System.out.println("Deposit Amount: "+amount);
            Balance += amount;
        }
    }

    public void Withdraw(int amount) {
        if(Balance < amount) {
            System.out.println("Insufficient Balance");
        } else {
            System.out.println("Withdrawal amount : "+amount );
            Balance -= amount;
        }
    }

    public int GetBalance() {
        return Balance;
    }

    public static void main(String[] args) {
        Bank b = new Bank();
        b.Deposit(3000);
        b.Withdraw(1000);
        System.out.println("Balance is : "+b.GetBalance());
    }
}