import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import java.sql.DatabaseMetaData;
import java.util.Date;
import java.time.LocalDate;

import java.time.LocalDateTime;

@WebServlet("/ReviewDAO")
public class ReviewDAO {

	private static final long serialVersionUID = 1L;
	private Connection connect = null;
	private Statement statement = null;
	private PreparedStatement preparedStatement = null;
	private ResultSet resultSet = null;

	public ReviewDAO() {

	}

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	protected void connect_func() throws SQLException {
		if (connect == null || connect.isClosed()) {
			try {
				Class.forName("com.mysql.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				throw new SQLException(e);
			}
			connect = (Connection) DriverManager
					.getConnection("jdbc:mysql://127.0.0.1:3306/testdb?" + "user=john&password=pass1234");
			System.out.println(connect);
		}
	}
	
	
	public boolean checkReview(String postuser, String url) throws SQLException {

		
		connect_func();

		String sql = "SELECT * from Video WHERE url ='" + url + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String url1 = resultSet.getString("url");
			String title = resultSet.getString("title");
			String description = resultSet.getString("description");
			String tags = resultSet.getString("tags");
			String comedian1 = resultSet.getString("comedian");
			String postuser1 = resultSet.getString("postuser");

			// Date postDate = new Date();

			LocalDate postDate = LocalDate.now();

			
			if(postuser1.equals(postuser))
				return true;
			else
				return false;
		}
		
		

		connect.close();

		return false;

	}
	
	
    public boolean insert(Review review) throws SQLException {

		connect_func();



		String sql = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
		preparedStatement.setString(1, review.email);
		preparedStatement.setString(2, review.url);
		preparedStatement.setString(3, review.rating);
		preparedStatement.setString(4, review.remark);


//		preparedStatement.executeUpdate();

		boolean rowInserted = preparedStatement.executeUpdate() > 0;
		preparedStatement.close();
		// disconnect();
		return rowInserted;
	}
	
	
}