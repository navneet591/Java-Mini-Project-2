import java.util.Scanner;

public class UI 
{
    public static void showDashboard() 
    {
        AccountService service = new AccountService();
        Scanner sc = new Scanner(System.in);

        while (true) 
        {
            System.out.println("\n🏦 ===== JAVA BANK SYSTEM ===== 🏦");
            System.out.print("🔢 Enter Account Number: ");
            int accNo = sc.nextInt();

            Account account = service.getAccount(accNo);

            if (account == null) 
            {
                System.out.println("❌ Account does not exist.");
                continue;
            }

            if (account.isLocked()) 
            {
                System.out.println("🚫 Account is locked. Contact bank.");
                continue;
            }

            // 🔐 PIN authentication
            int attempts = 3;
            while (attempts > 0) 
            {
                System.out.print("🔐 Enter PIN: ");
                int pin = sc.nextInt();

                if (pin == account.getPin()) 
                {
                    System.out.println("✅ Login successful!");
                    break;
                } 
                else 
                {
                    attempts--;
                    System.out.println("❌ Wrong PIN. Attempts left: " + attempts);
                }
            }

            if (attempts == 0) 
            {
                service.lockAccount(accNo);
                System.out.println("🚫 Account locked due to multiple wrong attempts.");
                continue;
            }

            // ✅ Account Menu Loop
            boolean isLoggedIn = true;

            while (isLoggedIn) 
            {
                System.out.println("\n📌 --- ACCOUNT MENU ---");
                System.out.println("1. View Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Display Account");
                System.out.println("5. Change PIN");
                System.out.println("6. Logout");
                System.out.print("👉 Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) 
                {
                    case 1:
                        service.loadBalance(account);
                        account.showBalance();
                        break;

                    case 2:
                        System.out.print("💵 Enter amount: ");
                        service.deposit(sc.nextInt(), account);
                        break;

                    case 3:
                        System.out.print("💸 Enter amount: ");
                        service.withdraw(sc.nextInt(), account);
                        break;

                    case 4:
                        account.display();
                        break;

                    case 5:
                        System.out.print("🔐 Enter old PIN: ");
                        int oldPin = sc.nextInt();
                        System.out.print("🆕 Enter new PIN: ");
                        int newPin = sc.nextInt();

                        // ✅ FIX: use service (not account)
                        service.changePin(account, oldPin, newPin);
                        break;

                    case 6:
                        System.out.println("👋 Logged out successfully.");
                        isLoggedIn = false; // ✅ logout only
                        break;

                    default:
                        System.out.println("❌ Invalid option.");
                }
            }
        }
    }
}