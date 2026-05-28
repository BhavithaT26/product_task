package product_task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertProductData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			try {
				Class.forName("org.postgresql.Driver");
				String url="jdbc:postgresql://localhost:5432/product_task?user=postgres&password=root";
				Connection connection =DriverManager.getConnection(url);
				String sql="insert into product values(101, 'laptop', 30000.0, 1)";
				Statement statement = connection.createStatement();
				statement.execute(sql);
				System.out.println("Data Inserted ");
				connection.close();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

}
