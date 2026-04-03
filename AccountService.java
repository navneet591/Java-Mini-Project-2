public class AccountService 
{
    private AccountRepsitory repository;

    // ✅ Constructor
    public AccountService() 
    {
        repository = new AccountRepsitory();
    }

    public Account getAccount(int accountNo)
    {
        return repository.getAccount(accountNo);
    }

    public void lockAccount(int accountNo) 
    {
        repository.updateLockStatus(accountNo);
    }

    public void loadBalance(Account account)
    {
        int balance = repository.getBalance(account.getAccountNo());
        account.setAmount(balance);
    }

    public void deposit(int amount, Account account) 
    {
        if (amount > 0) 
        {
            loadBalance(account);
            int total = account.getBalance() + amount;
            account.setAmount(total);
            repository.updateAmount(total, account.getAccountNo());
            System.out.println("✅ Deposit successful.");
        } 
        else 
        {
            System.out.println("❌ Invalid amount.");
        }
    }

    public void withdraw(int amount, Account account) 
    {
        if (amount <= 0) 
        {
            System.out.println("❌ Invalid amount.");
        }
        else
        {
            loadBalance(account);
            if (amount <= account.getBalance())
            {
                int total = account.getBalance() - amount;
                account.setAmount(total);
                repository.updateAmount(total, account.getAccountNo());
                System.out.println("✅ Withdraw successful.");
            }
            else
            {
                System.out.println("❌ Insufficient balance.");
            }
        }
    }

    // ✅ NEW METHOD (IMPORTANT)
    public void changePin(Account account, int oldPin, int newPin)
    {
        if (oldPin == account.getPin())
        {
            if (oldPin != newPin)
            {
                account.setPin(newPin); // update object
                repository.updatePin(account.getAccountNo(), newPin); // update DB
                System.out.println("✅ PIN changed successfully.");
            }
            else
            {
                System.out.println("❌ New PIN same as old PIN.");
            }
        }
        else
        {
            System.out.println("❌ Old PIN incorrect.");
        }
    }
}