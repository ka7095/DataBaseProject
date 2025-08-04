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
import java.time.LocalDateTime;
import java.sql.PreparedStatement;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import java.sql.DatabaseMetaData;


@WebServlet("/ComedianDAO")
public class ComedianDAO {

	private static final long serialVersionUID = 1L;
	private Connection connect = null;
	private Statement statement = null;
	private PreparedStatement preparedStatement = null;
	private ResultSet resultSet = null;
	
	
	public ComedianDAO() {
		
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
    
    
    // part 3
	public List<Comedian> getWhosCool() throws SQLException {

		connect_func();
		List<Comedian> listWhosCool = new ArrayList<Comedian>();

		String sql = "SELECT DISTINCT name FROM Comedian WHERE name IN(\r\n" + 
				"SELECT comedian From Video WHERE url IN (\r\n" + 
				"SELECT url FROM Review WHERE url NOT IN\r\n" + 
				"(SELECT url FROM Review WHERE rating != 'Excellent'))\r\n" + 
				"AND name NOT IN(\r\n" + 
				"SELECT comedian From Video WHERE url IN (\r\n" + 
				"(SELECT url FROM Review WHERE rating != 'Excellent'))\r\n" + 
				"))"; 
		


	
		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String name = resultSet.getString("name");
			Comedian cool = new Comedian(name);
			listWhosCool.add(cool);
			
		}

		connect.close();
		return listWhosCool;

	}
	
	public List<Comedian> getWhosNew() throws SQLException {

		connect_func();
		List<Comedian> listWhosNew = new ArrayList<Comedian>();

		String sql = "SELECT DISTINCT name FROM Comedian WHERE name IN(\r\n" + 
				"SELECT comedian From Video WHERE url IN (\r\n" + 
				"SELECT url FROM Video WHERE url NOT IN\r\n" + 
				"(SELECT url FROM Video WHERE postdate != curdate())))"; 
		



		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String name = resultSet.getString("name");
			Comedian New = new Comedian(name);
			listWhosNew.add(New);
			
		}

		connect.close();
		return listWhosNew;

	}
	
	public List<Comedian> getWhosHot() throws SQLException {

		connect_func();
		List<Comedian> listWhosHot = new ArrayList<Comedian>();
		
		String s = "DROP VIEW IF EXISTS mostReviews";

		PreparedStatement statement = connect.prepareStatement(s);

		statement.executeUpdate();
		
		String sq = "CREATE VIEW mostReviews(name, num) AS SELECT name, COUNT(*) FROM Comedian C, Video V, Review R WHERE R.url = V.url AND C.name = V.comedian GROUP BY C.name";

		PreparedStatement statement10 = connect.prepareStatement(sq);

		statement10.executeUpdate();
		
		

		String sql = "SELECT name, num FROM mostReviews ORDER BY num DESC LIMIT 3";


		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String name = resultSet.getString("name");
			Comedian hot = new Comedian(name);
			listWhosHot.add(hot);
			
		}

		connect.close();
		return listWhosHot;

	}
	
	public List<Comedian> getWhosTop() throws SQLException {

		connect_func();
		
        System.out.println("top1");

		List<Comedian> listWhosTop = new ArrayList<Comedian>();

		String s = "DROP VIEW IF EXISTS mostVideos"; 
		PreparedStatement statement = connect.prepareStatement(s);
		statement.executeUpdate();
		
        System.out.println("top2");

		String sq = "CREATE VIEW mostVideos(comedian, num) AS SELECT comedian, COUNT(*)FROM  Video GROUP BY comedian\r\n"; 
		PreparedStatement statement1 = connect.prepareStatement(sq);
		statement1.executeUpdate();
		
		
		
		String sql = "SELECT comedian FROM mostVideos WHERE num = (SELECT MAX(num) FROM mostVideos)"; 
		
		PreparedStatement statement2 = connect.prepareStatement(sql);
        System.out.println("top2");

		ResultSet resultSet = statement2.executeQuery();
        System.out.println("top4");

		while (resultSet.next()) {
			String comedian = resultSet.getString("comedian");
			Comedian top = new Comedian(comedian);
			listWhosTop.add(top);
			
		}

		connect.close();
        System.out.println("top3");

		return listWhosTop;
		

	}
	
	
	
	
    
    
    
    
    public boolean insert(Comedian comedian) throws SQLException {

		connect_func();



		String sql = "insert into  Comedian(firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
		preparedStatement.setString(1, comedian.firstname);
		preparedStatement.setString(2, comedian.lastname);
		preparedStatement.setString(3, comedian.name);
		preparedStatement.setString(4, comedian.birthplace);


//		preparedStatement.executeUpdate();

		boolean rowInserted = preparedStatement.executeUpdate() > 0;
		preparedStatement.close();
		// disconnect();
		return rowInserted;
	}

    
    
    public List<Comedian> listAllComedian() throws SQLException {
        List<Comedian> listComedian = new ArrayList<Comedian>();        
        String sql = "SELECT * from Comedian";     
        connect_func();      
        statement =  (Statement) connect.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
         
        while (resultSet.next()) {
        	String firstname = resultSet.getString("firstname");
            String lastname = resultSet.getString("lastname");
            String name = resultSet.getString("name");
            String birthplace = resultSet.getString("birthplace");
             
            Comedian comedian = new Comedian(firstname, lastname, name, birthplace);
            listComedian.add(comedian);
        }        
        resultSet.close();
        statement.close();         
        connect.close();        
        return listComedian;
    }
	
	
    	
}