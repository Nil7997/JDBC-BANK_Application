package Bank.configure;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection 
{
	public static Connection getConnection() throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd35","root","root");
		return con;
	}
}
