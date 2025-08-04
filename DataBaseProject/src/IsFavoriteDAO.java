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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.PreparedStatement;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import java.sql.DatabaseMetaData;


@WebServlet("/IsFavoriteDAO")
public class IsFavoriteDAO {

	private static final long serialVersionUID = 1L;
	private Connection connect = null;
	private Statement statement = null;
	private PreparedStatement preparedStatement = null;
	private ResultSet resultSet = null;
	
	
	public IsFavoriteDAO() {
		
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
  			      .getConnection("jdbc:mysql://127.0.0.1:3306/testdb?"
  			          + "user=john&password=pass1234");
            System.out.println(connect);
        }
    }
    
    
    public boolean insert(IsFavorite isfavorite) throws SQLException {

		connect_func();



		String sql = "insert into  IsFavorite(email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
		preparedStatement.setString(1, isfavorite.email);
		preparedStatement.setString(2, isfavorite.comedian);



//		preparedStatement.executeUpdate();

		boolean rowInserted = preparedStatement.executeUpdate() > 0;
		preparedStatement.close();
		// disconnect();
		return rowInserted;
	}
    
    
    public boolean delete(String email, String comedian) throws SQLException {

        String sql = "DELETE FROM IsFavorite WHERE email = ? AND comedian = ?";        

        connect_func();
        
        preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
        preparedStatement.setString(1, email);
        preparedStatement.setString(2, comedian);

         
        boolean rowDeleted = preparedStatement.executeUpdate() > 0;
        preparedStatement.close();
//        disconnect();
        return rowDeleted;  
	}
    
    
    
public boolean checkFavorite(String email, String comedian) throws SQLException {

		
		connect_func();

		String sql = "SELECT * from IsFavorite WHERE email ='" + email + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {

			String email1 = resultSet.getString("email");
			String comedian1 = resultSet.getString("comedian");


			
			if(comedian.equals(comedian1)) {


				return true;
				
			}
		}
		
		System.out.println("false");
		return false;
    
}
    
    
	public List<IsFavorite> getFavorite(String email) throws SQLException {

		connect_func();
		List<IsFavorite> listFavorite = new ArrayList<IsFavorite>();

		String sql = "SELECT * from IsFavorite WHERE email ='" + email + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String email1 = resultSet.getString("email");
			String comedian = resultSet.getString("comedian");


			IsFavorite favorite = new IsFavorite(email1, comedian);
			listFavorite.add(favorite);
		}

		connect.close();
		return listFavorite;

	}
    
	
	public List<IsFavorite> getCommonFavorite(String user1, String user2) throws SQLException {

		connect_func();
		List<IsFavorite> listCommonFavorite = new ArrayList<IsFavorite>();


		
		String sql = "SELECT DISTINCT comedian FROM IsFavorite where comedian IN(\r\n" + 
				"SELECT comedian FROM IsFavorite where email = '" + user1 + "')\r\n" + 
				"AND comedian IN\r\n" + 
				"(SELECT comedian FROM IsFavorite where email = '" + user2 + "');\r\n" + 
				"";
		



		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String comedian = resultSet.getString("comedian");
			IsFavorite cf = new IsFavorite(comedian);
			listCommonFavorite.add(cf);
			
		}

		connect.close();
		return listCommonFavorite;

	}
}