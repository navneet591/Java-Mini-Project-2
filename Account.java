public class Account 
{
    private int accountNo;
    private String holderName;
    private int pin;
    private int balance;
    private boolean locked;

    public Account(int accountNo, String holderName, int pin, int balance, boolean locked) 
    {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = balance;
        this.locked = locked;
    }

    public int getAccountNo()
    {
        return accountNo;
    }
    
    public String getHolderName()
    {
        return holderName;
    }

    public int getBalance()
    {
        return balance;
    }

    public void setAmount(int amount)
    {
        this.balance = amount;
    }

    public int getPin() 
    {
        return pin;
    }

    // ✅ IMPORTANT (needed for service)
    public void setPin(int pin)
    {
        this.pin = pin;
    }

    public boolean isLocked() 
    {
        return locked;
    }

    public void lockAccount() 
    {
        this.locked = true;
    }

    public void showBalance()
    {
        System.out.println("💰 Current Balance: ₹" + this.balance);
    }

    // ❌ REMOVED changePin() (handled in service layer)

    public void display() 
    {
        System.out.println("\n📄 --- Account Details ---");
        System.out.println("Account No  : " + accountNo);
        System.out.println("Holder Name : " + holderName);
        System.out.println("Balance     : " + balance);

        // ⚠️ Optional: Hide PIN for security
        System.out.println("Pin         : ****");
    }
}