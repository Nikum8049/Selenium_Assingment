package J007_ExceptionTryCatchDemo;

class InsuficientFundException extends RuntimeException
{

}

class HdfcBank
{
    double balance;

    public void getBalance()
    {
        System.out.println(balance);
    }
    public void deposit(double amt)
    {
        balance=balance+amt;
    }
    public void withdraw(double amt) throws InsuficientFundException {
        if (amt > balance) {
            double deficit = amt - balance;
            System.out.println("Sorry, insufficient balance, you need more " + deficit + " Rs. to perform this transaction");
            throw new InsuficientFundException();

        } else {
            balance = balance - amt;
            System.out.println("Withdrawl Successful. Remaining Balance: " + balance + "Rs.");
        }
    }
    }


public class BankExcepTryCatchDemo {
    public static void main(String[] args) {

        HdfcBank hb = new HdfcBank();
        hb.getBalance();

        hb.deposit(7000);
        hb.getBalance();

        hb.deposit(13000);
        hb.getBalance();
    try {
            hb.withdraw(100000);
        }
    catch (InsuficientFundException e)
    {
        e.printStackTrace();
    }
        System.out.println("Your Current Balnce is " );
        hb.getBalance();



    }
}
