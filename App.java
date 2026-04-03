import java.sql.Connection;
import java.sql.DriverManager;

public class App {

	public static void main(String[] args) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/school", "root", "Navneet@2004");
			System.out.println("Coonected.");
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}

}
