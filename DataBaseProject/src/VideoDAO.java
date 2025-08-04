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

@WebServlet("/VideoDAO")
public class VideoDAO {

	private static final long serialVersionUID = 1L;
	private Connection connect = null;
	private Statement statement = null;
	private PreparedStatement preparedStatement = null;
	private ResultSet resultSet = null;

	public VideoDAO() {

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

	/// part 3

	public String[] getPopularTags() throws SQLException {

		connect_func();

		String sql = "SELECT DISTINCT postuser FROM Video";

		PreparedStatement statement1 = connect.prepareStatement(sql);
		ResultSet resultSet = statement1.executeQuery();

		String[] email = new String[50];

		int i = 0;

		List<YouTubeUser> listUser = new ArrayList<YouTubeUser>();

		while (resultSet.next()) {

			email[i] = resultSet.getString("postuser");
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

		String sql1 = "SELECT DISTINCT tags FROM Video where postuser = '" + users[0] + "'";

		PreparedStatement statement2 = connect.prepareStatement(sql1);
		ResultSet resultSet1 = statement2.executeQuery();

		int f = 0;

		String[] tags1 = new String[50];
		while (resultSet1.next()) {

			String t = resultSet1.getString("tags");

			String[] tr = t.split(" ");
			for (int a = 0; a < tr.length; a++) {

				tags1[f] = tr[a];
				f++;
			}

		}

		PreparedStatement statement3;
		ResultSet resultSet2;
		String sqlq;

		String[][] ou = new String[u][50];

		for (int q = 1; q < u; q++) {

			sqlq = "SELECT DISTINCT tags FROM Video where postuser = '" + users[q] + "'";

			statement3 = connect.prepareStatement(sqlq);
			resultSet2 = statement3.executeQuery();

			int r = 0;

			String[] tagsu = new String[5];
			while (resultSet2.next()) {

				String t = resultSet2.getString("tags");
				System.out.println(t);

				String[] tr = t.split(" ");
				for (int a = 0; a < tr.length; a++) {

					tagsu[r] = tr[a];
					ou[q - 1][r] = tr[a];
					r++;

				}
			}
		}

		int v = 0;

		String[] result = new String[10];

		for (int s = 0; s < f; s++) {

			boolean b = false;

			for (int h = 0; h < ou.length; h++) {

				for (int l = 0; l < ou[h].length; l++) {

					if (tags1[s].equals(ou[h][l])) {

						b = true;
						break;
					}

				}

				if (!b)
					break;

			}

			if (b) {
				result[v] = tags1[s];
				v++;
			}
		}

		for (int n = 0; n < result.length; n++) {

			if (result[n] != null)
				System.out.println(result[n]);
		}

		connect.close();
		return result;

	}

	public boolean checkURL(String url) throws SQLException {

		connect_func();

		String sql = "SELECT * from Video WHERE url ='" + url + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet result1 = statement1.executeQuery();

		if (result1.next()) {
			return true;

		}

		connect.close();

		return false;

	}

	public boolean uploadNoMoreThanFive(String postuser) throws SQLException {

		connect_func();
		List<Video> listVideo = new ArrayList<Video>();
		String sql = "SELECT * from Video WHERE postuser ='" + postuser + "' AND postdate = CURDATE()";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String url = resultSet.getString("url");
			String title = resultSet.getString("title");
			String description = resultSet.getString("description");
			String tags = resultSet.getString("tags");
			String comedian1 = resultSet.getString("comedian");
			String postuser1 = resultSet.getString("postuser");

			// Date postDate = new Date();

			LocalDate postDate = LocalDate.now();

			System.out.println("sss");
			System.out.println(postDate);

			Video video = new Video(url, title, description, tags, comedian1, postuser1);
			listVideo.add(video);
		}

		connect.close();
		if (listVideo.size() >= 5)
			return true;
		else
			return false;

	}

	public boolean insert(Video video) throws SQLException {

		connect_func();

		LocalDateTime localDateTime = LocalDateTime.now();
		java.sql.Date date = java.sql.Date.valueOf(localDateTime.toLocalDate());

		String sql = "insert into  Video(url, title, description, tags, comedian,postdate, postuser) values (?, ?, ?, ?, ?, ?, ?)";
		preparedStatement = (PreparedStatement) connect.prepareStatement(sql);
		preparedStatement.setString(1, video.url);
		preparedStatement.setString(2, video.title);
		preparedStatement.setString(3, video.description);
		preparedStatement.setString(4, video.tags);
		preparedStatement.setString(5, video.comedian);
		preparedStatement.setDate(6, date);
		preparedStatement.setString(7, video.postuser);

//		preparedStatement.executeUpdate();

		boolean rowInserted = preparedStatement.executeUpdate() > 0;
		preparedStatement.close();
		// disconnect();
		return rowInserted;
	}

	public List<Video> getComedian(String comedian) throws SQLException {

		connect_func();
		List<Video> listVideo = new ArrayList<Video>();

		String sql = "SELECT * from Video WHERE comedian ='" + comedian + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String url = resultSet.getString("url");
			String title = resultSet.getString("title");
			String description = resultSet.getString("description");
			String tags = resultSet.getString("tags");
			String comedian1 = resultSet.getString("comedian");
			String postuser = resultSet.getString("postuser");

			// Date postDate = new Date();

			LocalDate postDate = LocalDate.now();

			System.out.println("sss");
			System.out.println(postDate);

			Video video = new Video(url, title, description, tags, comedian1, postuser);
			listVideo.add(video);
		}

		connect.close();
		return listVideo;

	}
	
	
	
	public List<Video> searchVideoProductive(String email) throws SQLException {

		connect_func();
		List<Video> listVideo = new ArrayList<Video>();

		String sql = "SELECT * from Video WHERE postuser ='" + email + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String url = resultSet.getString("url");
			String title = resultSet.getString("title");
			String description = resultSet.getString("description");
			String tags = resultSet.getString("tags");
			String comedian1 = resultSet.getString("comedian");
			String postuser = resultSet.getString("postuser");

			// Date postDate = new Date();

			LocalDate postDate = LocalDate.now();

			System.out.println("sss");
			System.out.println(postDate);

			Video video = new Video(url, title, description, tags, comedian1, postuser);
			listVideo.add(video);
		}

		connect.close();
		return listVideo;

	}

	public List<Video> getVideo(String email) throws SQLException {

		connect_func();
		List<Video> listVideo = new ArrayList<Video>();

		String sql = "SELECT * from Video WHERE postuser ='" + email + "'";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String url = resultSet.getString("url");
			String title = resultSet.getString("title");
			String description = resultSet.getString("description");
			String tags = resultSet.getString("tags");
			String comedian1 = resultSet.getString("comedian");
			String postuser = resultSet.getString("postuser");

			// Date postDate = new Date();

			LocalDate postDate = LocalDate.now();

			System.out.println("sss");
			System.out.println(postDate);

			Video video = new Video(url, title, description, tags, comedian1, postuser);
			listVideo.add(video);
		}

		connect.close();
		return listVideo;

	}

	public List<Video> getTags(String tags) throws SQLException {

		connect_func();

		List<Video> listVideo = new ArrayList<Video>();

		String[] tag = tags.split(" ");

		for (int i = 0; i < tag.length; i++) {

			String sql = "SELECT * from Video WHERE tags LIKE '%" + tag[i] + "%'";

			PreparedStatement statement1 = connect.prepareStatement(sql);

			ResultSet resultSet = statement1.executeQuery();

			while (resultSet.next()) {
				String url = resultSet.getString("url");
				String title = resultSet.getString("title");
				String description = resultSet.getString("description");
				String tags1 = resultSet.getString("tags");
				String comedian = resultSet.getString("comedian");
				String postuser = resultSet.getString("postuser");

				// Date postDate = new Date();

				LocalDate postDate = LocalDate.now();

				Video video = new Video(url, title, description, tags1, comedian, postuser);
				boolean b = true;

				for (int j = 0; j < listVideo.size(); j++) {

					String x = listVideo.get(j).url;
					String y = video.url;

					if (x.equals(y)) {

						b = false;
					}

				}

				if (b) {

					listVideo.add(video);

				}

			}

		}

		connect.close();
		return listVideo;

	}

	public List<Video> getPoorYoutubes() throws SQLException {

		connect_func();
		List<Video> listPoorYoutubes = new ArrayList<Video>();

		String sql = "SELECT * FROM Video WHERE url IN ( SELECT DISTINCT url FROM Review WHERE url NOT IN( SELECT url FROM Review WHERE rating <> 'Poor'))";

		PreparedStatement statement1 = connect.prepareStatement(sql);

		ResultSet resultSet = statement1.executeQuery();

		while (resultSet.next()) {
			String url = resultSet.getString("url");
			String title = resultSet.getString("title");
			String description = resultSet.getString("description");
			String comedian = resultSet.getString("comedian");
			System.out.println(url);

			Video poor = new Video(url, title, description, comedian);
			listPoorYoutubes.add(poor);

		}

		connect.close();
		// System.out.println(listPositiveReviewers);
		return listPoorYoutubes;

	}

}