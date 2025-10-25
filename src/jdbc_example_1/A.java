package jdbc_example_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class A {
public static void main(String[] args) {
	                                           // program to connect JDBC with database
	try {
		Connection connection=
				DriverManager.getConnection
				("jdbc:mysql://localhost:3306/db_1","root","test");
		System.out.println(connection);
	}
	
	
	
	catch (SQLException e) {
		
		e.printStackTrace();
	}
}

}
