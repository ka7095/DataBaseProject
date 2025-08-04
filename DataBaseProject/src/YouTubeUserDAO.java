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

@WebServlet("/YouTubeUserDAO")
public class YouTubeUserDAO {

	private static final long serialVersionUID = 1L;
	private Connection connect = null;
	private Statement statement = null;
	private PreparedStatement preparedStatement = null;
	private ResultSet resultSet = null;

	public YouTubeUserDAO() {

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

	/// part3

	public List<YouTubeUser> getMostProductiveUsers() throws SQLException {

		connect_func();
		List<YouTubeUser> listMostProductiveUsers = new ArrayList<YouTubeUser>();

		String sql = "DROP VIEW IF EXISTS mostVideosUsers";

		System.out.println("26");
		PreparedStatement statement1 = connect.prepareStatement(sql);

		statement1.executeUpdate();
		System.out.println("27");

		String sql1 = "CREATE VIEW mostVideosUsers (postuser, num) AS SELECT postuser, COUNT(*)FROM  Video GROUP BY postuser";

		System.out.println("26");
		PreparedStatement statement2 = connect.prepareStatement(sql1);

		statement2.executeUpdate();
		System.out.println("27");

		String sql2 = "SELECT postuser FROM mostVideosUsers WHERE num = (SELECT MAX(num) FROM mostVideosUsers)";

		System.out.println("26");
		PreparedStatement statement3 = connect.prepareStatement(sql2);

		ResultSet resultSet2 = statement3.executeQuery();
		System.out.println("27");

		while (resultSet2.next()) {
			String email = resultSet2.getString("postuser");
			YouTubeUser mostProductiveUsers = new YouTubeUser(email);
			listMostProductiveUsers.add(mostProductiveUsers);

		}

		connect.close();
		System.out.println(listMostProductiveUsers);
		return listMostProductiveUsers;

	}

	public List<YouTubeUser> getositiveReviewers() throws SQLException {

		connect_func();
		List<YouTubeUser> listPositiveReviewers = new ArrayList<YouTubeUser>();

		String sql = "  SELECT DISTINCT email FROM Review WHERE email NOT IN(\r\n"
				+ "  SELECT email FROM Review WHERE rating <> 'Excellent' AND rating <> 'Good')";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String email = resultSet.getString("email");

			YouTubeUser Positive = new YouTubeUser(email);
			listPositiveReviewers.add(Positive);

		}

		connect.close();
		// System.out.println(listPositiveReviewers);
		return listPositiveReviewers;

	}

	public boolean insert(YouTubeUser user) throws SQLException {
		connect_func();
		System.out.println("5");

		String sql = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
		preparedStatement.setString(1, user.firstName);
		preparedStatement.setString(2, user.lastName);
		preparedStatement.setString(3, user.email);
		preparedStatement.setInt(4, user.age);
		preparedStatement.setString(5, user.password);
//		preparedStatement.executeUpdate();

		boolean rowInserted = preparedStatement.executeUpdate() > 0;
		preparedStatement.close();
		// disconnect();
		return rowInserted;
	}

	public boolean getYouTubeUser(String email, String password) throws SQLException {

		connect_func();

		String sql = "SELECT * from YouTubeUser WHERE email ='" + email + "'";
		String sql2 = "SELECT * from YouTubeUser WHERE pass ='" + password + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);
		PreparedStatement statement2 = connect.prepareStatement(sql2);

		ResultSet result1 = statement1.executeQuery();
		ResultSet result2 = statement2.executeQuery();

		if (result1.next() && result2.next()) {
			return true;

		}

		connect.close();

		return false;

	}

	public boolean checkUsername(String username) throws SQLException {

		connect_func();

		String sql = "SELECT * from YouTubeUser WHERE email ='" + username + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet result1 = statement1.executeQuery();

		if (result1.next()) {
			return true;

		}

		connect.close();

		return false;

	}

	public void initializeTable() throws SQLException {

		connect_func();
		dropTable();
		createTable();
		insertTubles();
		connect.close();

	}

	public void dropTable() throws SQLException {
		String dropYouTubeUserTable = "DROP TABLE IF EXISTS YouTubeUser";
		statement = connect.createStatement();
		statement.executeUpdate(dropYouTubeUserTable);

		String dropVideoTable = "DROP TABLE IF EXISTS video";
		statement = connect.createStatement();
		statement.executeUpdate(dropVideoTable);

		String dropComedianTable = "DROP TABLE IF EXISTS comedian";
		statement = connect.createStatement();
		statement.executeUpdate(dropComedianTable);

		String dropreviewTable = "DROP TABLE IF EXISTS Review";
		statement = connect.createStatement();
		statement.executeUpdate(dropreviewTable);

		String dropIsFavoriteTable = "DROP TABLE IF EXISTS IsFavorite";
		statement = connect.createStatement();
		statement.executeUpdate(dropIsFavoriteTable);

	}

	public void createTable() throws SQLException {
		String createYouTubeUserTable = "CREATE TABLE YouTubeUser( \r\n" + "	firstName varchar(50),\r\n"
				+ "	lastName varchar(50),\r\n" + "	email varchar(50),\r\n" + "    age integer,\r\n"
				+ " unique(email),\r\n" + "    pass varchar(20)\r\n" + "    );";
		PreparedStatement statement2 = connect.prepareStatement(createYouTubeUserTable);
		statement2.executeUpdate();

		System.out.println("errrr");

		String createVideoTable = "CREATE TABLE Video(" + "url VARCHAR(50)," + " title VARCHAR(20),"
				+ " description VARCHAR(100), " + "tags VARCHAR(50)," + " comedian VARCHAR(40), " + "postdate DATE, "
				+ "postuser VARCHAR(20));";

		PreparedStatement statement3 = connect.prepareStatement(createVideoTable);
		statement3.executeUpdate();
		System.out.println("e3");

		String createComedianTable = "CREATE TABLE Comedian(" + "firstname VARCHAR(20)," + "lastname VARCHAR(20),"
				+ "name VARCHAR(40)," + "birthplace VARCHAR(20));";

		PreparedStatement statement4 = connect.prepareStatement(createComedianTable);
		statement4.executeUpdate();
		System.out.println("er44");

		String createReviewTable = "CREATE TABLE Review(" + "email VARCHAR(20)," + " url VARCHAR(50),"
				+ " rating VARCHAR(40)," + " remark VARCHAR(20));";

		PreparedStatement statement5 = connect.prepareStatement(createReviewTable);
		statement5.executeUpdate();
		System.out.println("er44");

		String createIsFavoriteTable = "CREATE TABLE IsFavorite(" + "email VARCHAR(20)," + " comedian VARCHAR(20));";

		PreparedStatement statement6 = connect.prepareStatement(createIsFavoriteTable);
		statement6.executeUpdate();
		System.out.println("er44");

	}

	public void insertTubles() throws SQLException {

		String sql = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
		preparedStatement.setString(1, "Khaled");
		preparedStatement.setString(2, "Abdulla");
		preparedStatement.setString(3, "k@w.e");
		preparedStatement.setInt(4, 22);
		preparedStatement.setString(5, "Khaled199");
		preparedStatement.executeUpdate();

		String sq2 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq2);
		preparedStatement.setString(1, "Rihat");
		preparedStatement.setString(2, "Rahman");
		preparedStatement.setString(3, "rihat@wyne.edu");
		preparedStatement.setInt(4, 20);
		preparedStatement.setString(5, "Rihat199");
		preparedStatement.executeUpdate();

		String sq3 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq3);
		preparedStatement.setString(1, "Omar");
		preparedStatement.setString(2, "Nagi");
		preparedStatement.setString(3, "omar@wyne.edu");
		preparedStatement.setInt(4, 21);
		preparedStatement.setString(5, "Omar199");
		preparedStatement.executeUpdate();

		String sq4 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq4);
		preparedStatement.setString(1, "Amer");
		preparedStatement.setString(2, "Moahmed");
		preparedStatement.setString(3, "amer@wyne.edu");
		preparedStatement.setInt(4, 20);
		preparedStatement.setString(5, "Amer199");
		preparedStatement.executeUpdate();

		String sq5 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq5);
		preparedStatement.setString(1, "Shiyong");
		preparedStatement.setString(2, "Lu");
		preparedStatement.setString(3, "lu@wyne.edu");
		preparedStatement.setInt(4, 20);
		preparedStatement.setString(5, "Shiyong199");
		preparedStatement.executeUpdate();

		String sq6 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq6);
		preparedStatement.setString(1, "Junwen");
		preparedStatement.setString(2, "Liu");
		preparedStatement.setString(3, "junwen@wyne.edu");
		preparedStatement.setInt(4, 20);
		preparedStatement.setString(5, "Liu199");
		preparedStatement.executeUpdate();

		String sq7 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq7);
		preparedStatement.setString(1, "John");
		preparedStatement.setString(2, "Ford");
		preparedStatement.setString(3, "john@wyne.edu");
		preparedStatement.setInt(4, 25);
		preparedStatement.setString(5, "John199");
		preparedStatement.executeUpdate();

		String sq8 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq8);
		preparedStatement.setString(1, "Mike");
		preparedStatement.setString(2, "John");
		preparedStatement.setString(3, "mike@wyne.edu");
		preparedStatement.setInt(4, 27);
		preparedStatement.setString(5, "Mike199");
		preparedStatement.executeUpdate();

		String sq9 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq9);
		preparedStatement.setString(1, "Mohamed");
		preparedStatement.setString(2, "Abdulla");
		preparedStatement.setString(3, "mohamed@wyne.edu");
		preparedStatement.setInt(4, 21);
		preparedStatement.setString(5, "Mohamed199");
		preparedStatement.executeUpdate();

		String sq10 = "insert into  YouTubeUser(firstName, lastName, email, age, pass) values (?, ?, ?, ?, ? )";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq10);
		preparedStatement.setString(1, "Ahmed");
		preparedStatement.setString(2, "MD");
		preparedStatement.setString(3, "ahmed@wyne.edu");
		preparedStatement.setInt(4, 29);
		preparedStatement.setString(5, "Ahmed199");
		preparedStatement.executeUpdate();

		String sq11 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq11);
		preparedStatement.setString(1, "Khaled");
		preparedStatement.setString(2, "abdulla");
		preparedStatement.setString(3, "comedian1");
		preparedStatement.setString(4, "yemen");
		preparedStatement.executeUpdate();

		String sq12 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq12);
		preparedStatement.setString(1, "rihat");
		preparedStatement.setString(2, "rahman");
		preparedStatement.setString(3, "comedian2");
		preparedStatement.setString(4, "bengal");
		preparedStatement.executeUpdate();

		String sq13 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq13);
		preparedStatement.setString(1, "john");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian3");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq14 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq14);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian4");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq15 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq15);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian5");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq16 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq16);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian6");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq17 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq17);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian7");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq18 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq18);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian8");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq19 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq19);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian9");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq20 = "insert into Comedian (firstname, lastname, name, birthplace) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq20);
		preparedStatement.setString(1, "moe");
		preparedStatement.setString(2, "lu");
		preparedStatement.setString(3, "comedian10");
		preparedStatement.setString(4, "usa");
		preparedStatement.executeUpdate();

		String sq21 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq21);
		preparedStatement.setString(1, "youtube.com");
		preparedStatement.setString(2, "Top 10 Funny Videos");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "funny");
		preparedStatement.setString(5, "comedian1");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "rihat@wyne.edu");
		preparedStatement.executeUpdate();

		String sq22 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, curdate(), ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq22);
		preparedStatement.setString(1, "facebook.com");
		preparedStatement.setString(2, "Top 10 Movies");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "comedy");
		preparedStatement.setString(5, "comedian5");
		preparedStatement.setString(6, "rihat@wyne.edu");
		preparedStatement.executeUpdate();

		String sq23 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq23);
		preparedStatement.setString(1, "you.com");
		preparedStatement.setString(2, "CS tutorial");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "action");
		preparedStatement.setString(5, "comedian2");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "rihat@wyne.edu");
		preparedStatement.executeUpdate();

		String sq24 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, curdate(), ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq24);
		preparedStatement.setString(1, "tube.com");
		preparedStatement.setString(2, "Avengers");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "informative");
		preparedStatement.setString(5, "comedian4");
		preparedStatement.setString(6, "rihat@wyne.edu");
		preparedStatement.executeUpdate();

		String sq25 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq25);
		preparedStatement.setString(1, "ye.com");
		preparedStatement.setString(2, "Comedy Video");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "comedy");
		preparedStatement.setString(5, "comedian3");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "mike@wyne.edu");
		preparedStatement.executeUpdate();

		String sq26 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, curdate(), ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq26);
		preparedStatement.setString(1, "book.com");
		preparedStatement.setString(2, "Action Movie");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "funny");
		preparedStatement.setString(5, "comedian3");
		preparedStatement.setString(6, "mike@wyne.edu");
		preparedStatement.executeUpdate();
		
		
		String sq60 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq60);
		preparedStatement.setString(1, "a.com");
		preparedStatement.setString(2, "Action Movie");
		preparedStatement.setString(3, "funny video");
		preparedStatement.setString(4, "unique");
		preparedStatement.setString(5, "comedian7");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "lu@wyne.edu");
		preparedStatement.executeUpdate();
		
		
		String sq61 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq61);
		preparedStatement.setString(1, "b.com");
		preparedStatement.setString(2, "Meme Video");
		preparedStatement.setString(3, "Meme Video");
		preparedStatement.setString(4, "None");
		preparedStatement.setString(5, "comedian9");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "k@w.e");
		preparedStatement.executeUpdate();
		
		
		String sq63 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq63);
		preparedStatement.setString(1, "c.com");
		preparedStatement.setString(2, "Comedy Video");
		preparedStatement.setString(3, "Funny Compilation");
		preparedStatement.setString(4, "tag");
		preparedStatement.setString(5, "comedian10");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "mike@wyne.edu");
		preparedStatement.executeUpdate();
		
		String sq64 = "insert into Video(url, title, description, tags,comedian, postdate, postuser ) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq64);
		preparedStatement.setString(1, "d.com");
		preparedStatement.setString(2, "Tutorial Video");
		preparedStatement.setString(3, "Funny Compilation");
		preparedStatement.setString(4, "simple");
		preparedStatement.setString(5, "comedian3");
		preparedStatement.setString(6, "2020-11-11");
		preparedStatement.setString(7, "rihat@wyne.edu");
		preparedStatement.executeUpdate();

		String sq27 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq27);
		preparedStatement.setString(1, "mike@wyne.edu");
		preparedStatement.setString(2, "tube.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();

		
		String sq28 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq28);
		preparedStatement.setString(1, "mike@wyne.edu");
		preparedStatement.setString(2, "facebook.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		
		String sq29 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq29);
		preparedStatement.setString(1, "john@wyne.edu");
		preparedStatement.setString(2, "book.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		
		String sq30 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq30);
		preparedStatement.setString(1, "john@wyne.edu");
		preparedStatement.setString(2, "youtube.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		
		String sq31 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq31);
		preparedStatement.setString(1, "amer@wyne.edu");
		preparedStatement.setString(2, "book.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		String sq32 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq32);
		preparedStatement.setString(1, "mike@wyne.edu");
		preparedStatement.setString(2, "ye.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		String sq33 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq33);
		preparedStatement.setString(1, "john@wyne.edu");
		preparedStatement.setString(2, "tube.com");
		preparedStatement.setString(3, "Excellent");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		
		String sq50 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq50);
		preparedStatement.setString(1, "ahmed@wyne.edu");
		preparedStatement.setString(2, "a.com");
		preparedStatement.setString(3, "Poor");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		String sq51 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq51);
		preparedStatement.setString(1, "junwen@wyne.edu");
		preparedStatement.setString(2, "b.com");
		preparedStatement.setString(3, "Poor");
		preparedStatement.setString(4, "nice");
		preparedStatement.executeUpdate();
		
		String sq52 = "insert into  Review(email, url, rating, remark) values (?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq52);
		preparedStatement.setString(1, "ahmed@wyne.edu");
		preparedStatement.setString(2, "c.com");
		preparedStatement.setString(3, "Poor");
		preparedStatement.setString(4, "Poor");
		preparedStatement.executeUpdate();
		
		String sq34 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq34);
		preparedStatement.setString(1, "k@w.e");
		preparedStatement.setString(2, "comedian1");
		preparedStatement.executeUpdate();
		
		String sq35 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq35);
		preparedStatement.setString(1, "k@w.e");
		preparedStatement.setString(2, "comedian3");
		preparedStatement.executeUpdate();
		
		String sq36 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq36);
		preparedStatement.setString(1, "k@w.e");
		preparedStatement.setString(2, "comedian5");
		preparedStatement.executeUpdate();
		
		
		String sq37 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq37);
		preparedStatement.setString(1, "rihat@wyne.edu");
		preparedStatement.setString(2, "comedian1");
		preparedStatement.executeUpdate();
		
		String sq38 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq38);
		preparedStatement.setString(1, "rihat@wyne.edu");
		preparedStatement.setString(2, "comedian2");
		preparedStatement.executeUpdate();
		
		
		String sq39 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq39);
		preparedStatement.setString(1, "rihat@wyne.edu");
		preparedStatement.setString(2, "comedian3");
		preparedStatement.executeUpdate();
		
		
		String sq40 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq40);
		preparedStatement.setString(1, "rihat@wyne.edu");
		preparedStatement.setString(2, "comedian5");
		preparedStatement.executeUpdate();
		

		String sq41 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq41);
		preparedStatement.setString(1, "mike@wyne.edu");
		preparedStatement.setString(2, "comedian5");
		preparedStatement.executeUpdate();
		
		String sq42 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq42);
		preparedStatement.setString(1, "mike@wyne.edu");
		preparedStatement.setString(2, "comedian1");
		preparedStatement.executeUpdate();
		
		String sq43 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq43);
		preparedStatement.setString(1, "john@wyne.edu");
		preparedStatement.setString(2, "comedian5");
		preparedStatement.executeUpdate();
		
		String sq44 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq44);
		preparedStatement.setString(1, "john@wyne.edu");
		preparedStatement.setString(2, "comedian1");
		preparedStatement.executeUpdate();
		
		String sq45 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq45);
		preparedStatement.setString(1, "omar@wyne.edu");
		preparedStatement.setString(2, "comedian5");
		preparedStatement.executeUpdate();
		
		String sq46 = "insert into IsFavorite (email, comedian) values (?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sq46);
		preparedStatement.setString(1, "omar@wyne.edu");
		preparedStatement.setString(2, "comedian1");
		preparedStatement.executeUpdate();
		
	}

	public List<YouTubeUser> listAllUser() throws SQLException {
		List<YouTubeUser> listUser = new ArrayList<YouTubeUser>();
		String sql = "SELECT * from YouTubeUser";
		connect_func();
		statement = (Statement) connect.createStatement();
		ResultSet resultSet = statement.executeQuery(sql);

		while (resultSet.next()) {
			String email = resultSet.getString("email");

			YouTubeUser user = new YouTubeUser(email);
			listUser.add(user);
		}
		resultSet.close();
		statement.close();
		connect.close();
		return listUser;
	}

	public String[] getTwinUsers() throws SQLException {

		connect_func();

		String sql = "SELECT DISTINCT email FROM IsFavorite";

		PreparedStatement statement1 = connect.prepareStatement(sql);
		ResultSet resultSet = statement1.executeQuery();

		String[] email = new String[50];

		int i = 0;

		List<YouTubeUser> listUser = new ArrayList<YouTubeUser>();

		while (resultSet.next()) {

			email[i] = resultSet.getString("email");
			YouTubeUser user = new YouTubeUser(email[i]);
			i++;
			listUser.add(user);
		}

		String[] users = new String[100];
		int u = 0;

		for (int y = 0; y < listUser.size(); y++) {

			users[y] = listUser.get(y).email;
			u++;

		}

		String[][] fvList = new String[u][10];
		PreparedStatement statement3;
		ResultSet resultSet2;
		String sqlq;

		String[][] ou = new String[u][50];

		for (int q = 0; q < u; q++) {

			sqlq = "SELECT comedian FROM IsFavorite where email = '" + users[q]
					+ "' ORDER BY CAST(comedian AS UNSIGNED) , comedian";

			statement3 = connect.prepareStatement(sqlq);
			resultSet2 = statement3.executeQuery();

			int r = 0;

			String[] tagsu = new String[5];
			while (resultSet2.next()) {

				String fv = resultSet2.getString("comedian");
				fvList[q][r] = fv;
				r++;

			}
		}

		for (int m = 0; m < u; m++) {

			System.out.println(users[m]);
			for (int n = 0; n < fvList[m].length; n++) {

				if (fvList[m][n] != null)
					System.out.print(fvList[m][n] + " ");
			}

			System.out.println();
		}

		String[] result = new String[2];

		for (int m = 0; m < u - 1; m++) {

			for (int n = m + 1; n < u; n++) {

				boolean b = true;

				for (int a = 0; a < fvList[m].length; a++) {

					if ((fvList[m][a] == null) && (fvList[n][a] == null)) {

						System.out.println("break");
						break;
					}

					if (!(fvList[m][a].equals(fvList[n][a]))) {

						b = false;
						break;
					}

					else
						System.out.println("equal");
					if (!b)
						break;
				}

				if (b == true) {

					result[0] = users[m];
					result[1] = users[n];
					break;
				}

			}

		}

		System.out.println(result[0] + " " + result[1]);

		connect.close();
		return result;

	}

}