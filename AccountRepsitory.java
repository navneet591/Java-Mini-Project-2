import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountRepsitory 
{
    private Connection cn; 

    public AccountRepsitory()
    {
        cn = DbConnection.getConnection();
    }

    public Account getAccount(int accountNo)
    {
        try 
        {
            PreparedStatement ps = cn.prepareStatement(
                "select * from accounts where account_no = ?"
            );
            ps.setInt(1, accountNo);

            ResultSet rst = ps.executeQuery();

            if (rst.next())
            {
                return new Account(
                    accountNo,
                    rst.getString(2),      // holder_name
                    rst.getInt(3),         // pin
                    rst.getInt("amount"),  // balance
                    rst.getBoolean(5)      // locked
                );
            }
        } 
        catch(Exception ex) 
        {
            System.out.println(ex);
        }
        return null;
    }

    public void updateLockStatus(int accountNo) 
    {
        try 
        {
            PreparedStatement ps = cn.prepareStatement(
                "update accounts set locked = true where account_no = ?"
            );
            ps.setInt(1, accountNo);
            ps.executeUpdate();
        }
        catch(Exception ex)
        {
            System.out.println(ex);
        }
    }

    public int getBalance(int accountNo) 
    {
        try 
        {
            PreparedStatement ps = cn.prepareStatement(
                "select amount from accounts where account_no = ?"
            );
            ps.setInt(1, accountNo);

            ResultSet rst = ps.executeQuery();

            if (rst.next())   // ✅ safe check added
            {
                return rst.getInt(1);
            }
        }
        catch(Exception ex) 
        {
            System.out.println(ex);
        }
        return 0;
    }

    public void updateAmount(int total, int accountNo) 
    {
        try
        {
            PreparedStatement ps = cn.prepareStatement(
                "update accounts set amount = ? where account_no = ?"
            );
            ps.setInt(1, total);
            ps.setInt(2, accountNo);
            ps.executeUpdate();
        }
        catch(Exception ex)
        {
            System.out.println(ex);
        }
    }

    // ✅ NEW METHOD (VERY IMPORTANT)
    public void updatePin(int accountNo, int newPin)
    {
        try
        {
            PreparedStatement ps = cn.prepareStatement(
                "update accounts set pin = ? where account_no = ?"
            );
            ps.setInt(1, newPin);
            ps.setInt(2, accountNo);
            ps.executeUpdate();
        }
        catch(Exception ex)
        {
            System.out.println(ex);
        }
    }
}