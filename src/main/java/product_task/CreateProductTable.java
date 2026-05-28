package product_task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateProductTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			try {
				Class.forName("org.postgresql.Driver");
				String url="jdbc:postgresql://localhost:5432/product_task?user=postgres&password=root";
				Connection connection =DriverManager.getConnection(url);
				String sql="create table product(id integer primary key, name character varying, price double precision, quantity integer)";
				Statement statement = connection.createStatement();
				statement.execute(sql);
				System.out.println("Table has been created");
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
