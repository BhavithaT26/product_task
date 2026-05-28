package product_task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateProductData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			try {
				Class.forName("org.postgresql.Driver");
				String url="jdbc:postgresql://localhost:5432/product_task?user=postgres&password=root";
				Connection connection =DriverManager.getConnection(url);
				String sql="update product set price=15 where name='pen' ";
				Statement statement = connection.createStatement();
				statement.execute(sql);
				System.out.println("Data Updated ");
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
