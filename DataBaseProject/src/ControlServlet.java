import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.time.LocalDate;

import java.util.Date;

/**
 * ControllerServlet.java This servlet acts as a page controller for the
 * application, handling all requests from the user.
 * 
 * @author www.codejava.net
 */
public class ControlServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private YouTubeUserDAO userDAO;
	private VideoDAO vDAO;
	private ComedianDAO cDAO;
	private ReviewDAO rDAO;
	private IsFavoriteDAO iDAO;
	
	public void init() {
		userDAO = new YouTubeUserDAO();
		vDAO = new VideoDAO();
		cDAO = new ComedianDAO();
		rDAO = new ReviewDAO();
		iDAO = new IsFavoriteDAO();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getServletPath();
		System.out.println(action);
		try {
			switch (action) {
			case "/insert":
				insertUser(request, response);
				break;

			case "/insertVideo":
				System.out.println(1);
				insertVideo(request, response);
				System.out.println(20);
				break;

			case "/login":
				login(request, response);
				break;

			case "/initialize":
				initialize(request, response);
				break;

			case "/searchComedian":
				searchComedian(request, response);
				break;

			case "/searchTags":
				searchTags(request, response);
				break;
				
			case "/searchVideo":
				searchVideo(request, response);
				break;	

			case "/homePage":
				homePage(request, response);
				break;
				
			case "/rootHomePage":
				rootHomePage(request, response);
				break;
				
			case "/rootComediansSearchResult":
				rootComediansSearchResult(request, response);
				break;

			case "/reviewPage":
				reviewPage(request, response);
				break;

			case "/insertComedian":
				insertComedian(request, response);
				break;
				
			case "/insertFavorite":
				insertFavorite(request, response);
				break;

			case "/searchPage":
				searchPage(request, response);
				break;

			case "/addComedian":
				addComedian(request, response);
				break;

			case "/insertReview":
				insertReview(request, response);
				break;
				
			case "/playVideo":
				playVideo(request, response);
				break;
				
			case "/listFavorite":
				listFavorite(request, response);
				break;
				
			case "/rootListFavorite":
				rootListFavorite(request, response);
				break;
				
			case "/deleteFavorite":
				deleteFavorite(request, response);
				break;

			case "/uploadVideo":
				// response.sendRedirect("upload.jsp");
				uploadVideo(request, response);
				break;

			case "/register":
				response.sendRedirect("registration.jsp");
				break;
			
				
			// all cases for part 3
			
			case "/cool":
				System.out.println("cool");

				whosCool(request, response);
				break;
				
			case "/new":
				whosNew(request, response);
				break;
			case "/hot":
				whosHot(request, response);
				break;
			case "/top":
				whosTop(request, response);
				break;
			case "/popularTags":
				popularTags(request, response);
				break;
			case "/listAllUser":
				listAllUser(request, response);
				break;
			case "/commonFavoriteComedian":
				commonFavoriteComedian(request, response);
				break;
			case "/mostProductiveUsers":
				mostProductiveUsers(request, response);
				break;
			case "/searchVideoProductive":
				searchVideoProductive(request, response);
				break;
			case "/positiveReviewers":
				positiveReviewers(request, response);
				break;
			case "/poorYoutubes":
				poorYoutubes(request, response);
				break;
			case "/twinUsers":
				twinUsers(request, response);
				break;
			default:
				// ....
				break;
			}
		} catch (SQLException ex) {
			throw new ServletException(ex);
		}
	}
	
	
	
	
	// all function for part 3
	
	private void whosCool(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		//String email = request.getParameter("postuser");
		String postuser = request.getParameter("postuser");

		List<Comedian> listWhosCool = cDAO.getWhosCool();
		request.setAttribute("postuser", postuser);
		
		request.setAttribute("listWhosCool", listWhosCool);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listWhosCool.jsp");
		dispatcher.forward(request, response);


	}
	
	
	private void whosNew(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Comedian> listWhosNew = cDAO.getWhosNew();		
		request.setAttribute("listWhosNew", listWhosNew);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listWhosNew.jsp");
		dispatcher.forward(request, response);
	}
	
	
	private void whosHot(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Comedian> listWhosHot = cDAO.getWhosHot();		
		request.setAttribute("listWhosHot", listWhosHot);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listWhosHot.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void whosTop(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Comedian> listWhosTop = cDAO.getWhosTop();		
		request.setAttribute("listWhosTop", listWhosTop);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listWhosTop.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void popularTags(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException , ServletException{

		String[] list = vDAO.getPopularTags();
		
		int l = 0;
		
		for(int i = 0; i <list.length; i++) {
			
			if(list[i] == null)
				break;
			l++;
		}
		String[] listPopularTags = new String[l];
		
		for(int i = 0; i < l; i++)
			listPopularTags[i] = list[i];
			
		request.setAttribute("listPopularTags", listPopularTags);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listPopularTags.jsp");
		dispatcher.forward(request, response);
	}
	
	
	private void commonFavoriteComedian(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {

		String user1 = request.getParameter("user1");
		String user2 = request.getParameter("user2");
		
		System.out.println(user1);
		System.out.println(user2);
		
		List<IsFavorite> listCommonFavorite = iDAO.getCommonFavorite(user1, user2);

		request.setAttribute("listCommonFavorite", listCommonFavorite);

	
		RequestDispatcher dispatcher = request.getRequestDispatcher("listCommonFavoriteComedian.jsp");
		dispatcher.forward(request, response);

	}
	
	private void mostProductiveUsers(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<YouTubeUser> listMostProductiveUsers = userDAO.getMostProductiveUsers();	
		
		request.setAttribute("listMostProductiveUsers", listMostProductiveUsers);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listMostProductiveUsers.jsp");
		dispatcher.forward(request, response);

	}
	
	private void positiveReviewers(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {

		List<YouTubeUser> listPositiveReviewers = userDAO.getositiveReviewers();		
		request.setAttribute("listPositiveReviewers", listPositiveReviewers);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listPositiveReviewers.jsp");
		dispatcher.forward(request, response);
		//System.out.println(listPositiveReviewers);
		

	}
	
	
	private void poorYoutubes(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Video> listPoorYoutubes = vDAO.getPoorYoutubes();		
		
		request.setAttribute("listPoorYoutubes", listPoorYoutubes);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listPoorYoutubes.jsp");
		dispatcher.forward(request, response);
	}
	
	private void twinUsers(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {


		String[] listTwinUsers = userDAO.getTwinUsers();		
		request.setAttribute("listTwinUsers", listTwinUsers);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listTwinUsers.jsp");
		dispatcher.forward(request, response);
	}
	

	
	private void searchVideo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {

		System.out.println("13");
		//String comedian = request.getParameter("comedian");

		String email = request.getParameter("email");
        System.out.println(email + "email");
		List<Video> listVideo = vDAO.getVideo(email);
		request.setAttribute("postuser", email);
		request.setAttribute("listVideo", listVideo);
		RequestDispatcher dispatcher = request.getRequestDispatcher("SearchResultVideo.jsp");
		dispatcher.forward(request, response);

	}
	

	private void insertUser(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {

		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String username = request.getParameter("username");
		int age = Integer.parseInt(request.getParameter("age"));
		String password = request.getParameter("password");

		if (userDAO.checkUsername(username))
			response.sendRedirect("failedRegistration.jsp");

		else {

			YouTubeUser newUser = new YouTubeUser(firstName, lastName, username, age, password);
			userDAO.insert(newUser);
			response.sendRedirect("message.jsp");
		}

	}

	private void insertVideo(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		System.out.println(2);

		String url = request.getParameter("url");
		String title = request.getParameter("title");
		String description = request.getParameter("description");
		String tags = request.getParameter("tags");
		String comedian = request.getParameter("comedian");
		String postuser = request.getParameter("postuser");

		request.setAttribute("postuser", postuser);

		if (vDAO.checkURL(url)) {

			RequestDispatcher dispatcher = request.getRequestDispatcher("urlExists.jsp");
			dispatcher.forward(request, response);

		}

		else {
			Video newVideo = new Video(url, title, description, tags, comedian, postuser);

			System.out.println(4);
			vDAO.insert(newVideo);
			System.out.println(18);

			RequestDispatcher dispatcher = request.getRequestDispatcher("uploadConfirmation.jsp");
			dispatcher.forward(request, response);

		}

	}

	private void insertComedian(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		System.out.println("hereeeeeeeeeee");

		String firstname = request.getParameter("firstname");
		String lastname = request.getParameter("lastname");
		String name = request.getParameter("name");
		String birthplace = request.getParameter("birthplace");
		String postuser = request.getParameter("postuser");

		Comedian newComedian = new Comedian(firstname, lastname, name, birthplace);

		System.out.println(4);
		cDAO.insert(newComedian);
		System.out.println(18);

		request.setAttribute("postuser", postuser);
		RequestDispatcher dispatcher = request.getRequestDispatcher("addComedianConfirmation.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void insertFavorite(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		System.out.println("hereeeeeeeeeee");

		String email = request.getParameter("postuser");
		String comedian = request.getParameter("comedian");

		String postuser = request.getParameter("postuser");

		IsFavorite isfavorite = new IsFavorite(email, comedian);
		
		request.setAttribute("postuser", postuser);
		request.setAttribute("comedian", comedian);
		
		if(iDAO.checkFavorite(email, comedian))
		{


			RequestDispatcher dispatcher = request.getRequestDispatcher("alreadyFavorite.jsp");
			dispatcher.forward(request, response);
		}
		
		else {
			
			iDAO.insert(isfavorite);

		

		RequestDispatcher dispatcher = request.getRequestDispatcher("addFavoriteConfirmation.jsp");
		dispatcher.forward(request, response);
		}
	}
	
	
	private void deleteFavorite(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {


		String email = request.getParameter("postuser");
		String comedian = request.getParameter("comedian");
		
		System.out.println(comedian);

		String postuser = request.getParameter("postuser");

		System.out.println(4);
		iDAO.delete(email, comedian);
		System.out.println(18);

		request.setAttribute("postuser", postuser);
		request.setAttribute("comedian", comedian);
		RequestDispatcher dispatcher = request.getRequestDispatcher("deleteConfirmation.jsp");
		dispatcher.forward(request, response);

		
		
	}
	

	private void addComedian(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		String postuser = request.getParameter("postuser");

		request.setAttribute("postuser", postuser);
		RequestDispatcher dispatcher = request.getRequestDispatcher("insertComedian.jsp");
		dispatcher.forward(request, response);

	}

	private void insertReview(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		String email = request.getParameter("postuser");
		String url = request.getParameter("url");
		String rating = request.getParameter("rating");
		String remark = request.getParameter("remark");

		

		String postuser = request.getParameter("postuser");
		
		


		Review review = new Review(email, url, rating, remark);

		System.out.println(4);
		rDAO.insert(review);
		System.out.println(18);

		request.setAttribute("postuser", postuser);
		RequestDispatcher dispatcher = request.getRequestDispatcher("reviewConfirmation.jsp");
		dispatcher.forward(request, response);

	}

	private void searchPage(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		String postuser = request.getParameter("postuser");

		request.setAttribute("postuser", postuser);
		RequestDispatcher dispatcher = request.getRequestDispatcher("search.jsp");
		dispatcher.forward(request, response);

	}

	private void login(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		// YouTubeUserDAO userDao = new YouTubeUserDAO();
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		String destPage;

		if (username.equals("root") && password.equals("pass1234"))
			response.sendRedirect("root.jsp");

		else if (userDAO.getYouTubeUser(username, password)) {

			request.setAttribute("postuser", username);
			RequestDispatcher dispatcher = request.getRequestDispatcher("logout.jsp");
			dispatcher.forward(request, response);

		}

		else
			response.sendRedirect("failedMessage.jsp");

	}

	private void homePage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		// YouTubeUserDAO userDao = new YouTubeUserDAO();
		System.out.println("13");
		String postuser = request.getParameter("postuser");

		String destPage;

		request.setAttribute("postuser", postuser);
		RequestDispatcher dispatcher = request.getRequestDispatcher("logout.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void rootHomePage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		// YouTubeUserDAO userDao = new YouTubeUserDAO();
		System.out.println("13");
		String postuser = request.getParameter("postuser");

		String destPage;

		request.setAttribute("postuser", postuser);
		RequestDispatcher dispatcher = request.getRequestDispatcher("root.jsp");
		dispatcher.forward(request, response);

	}
	
	private void playVideo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		// YouTubeUserDAO userDao = new YouTubeUserDAO();
		System.out.println("13");
		String postuser = request.getParameter("postuser");
		String title = request.getParameter("title");
		String comedian = request.getParameter("comedian");

		String destPage;

		request.setAttribute("postuser", postuser);
		request.setAttribute("title", title);
		request.setAttribute("comedian", comedian);
		RequestDispatcher dispatcher = request.getRequestDispatcher("play.jsp");
		dispatcher.forward(request, response);

	}


	private void reviewPage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		// YouTubeUserDAO userDao = new YouTubeUserDAO();
		System.out.println("13");
		String postuser = request.getParameter("postuser");
		String url = request.getParameter("url");

		String destPage;
		
		
		if(rDAO.checkReview(postuser, url)) {
			
			request.setAttribute("postuser", postuser);
			RequestDispatcher dispatcher = request.getRequestDispatcher("ownVideo.jsp");
			dispatcher.forward(request, response);
		}
		
		request.setAttribute("url", url);

		request.setAttribute("postuser", postuser);
		
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("review.jsp");
		dispatcher.forward(request, response);

	}

	private void initialize(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {

		YouTubeUserDAO userDao = new YouTubeUserDAO();
		userDao.initializeTable();
		response.sendRedirect("initializeConfirmation.jsp");

	}

	private void searchComedian(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {

		System.out.println("13");
		String comedian = request.getParameter("comedian");

		String postuser = request.getParameter("postuser");

		List<Video> listVideo = vDAO.getComedian(comedian);
		request.setAttribute("postuser", postuser);
		request.setAttribute("listVideo", listVideo);
		RequestDispatcher dispatcher = request.getRequestDispatcher("SearchResultComedian.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void rootComediansSearchResult(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {

		System.out.println("13");
		String comedian = request.getParameter("comedian");

		String postuser = request.getParameter("postuser");

		List<Video> listVideo = vDAO.getComedian(comedian);
		request.setAttribute("postuser", postuser);
		request.setAttribute("listVideo", listVideo);
		RequestDispatcher dispatcher = request.getRequestDispatcher("rootComediansSearchResult.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void searchVideoProductive(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {

		System.out.println("13");
		String email = request.getParameter("email");

		String postuser = request.getParameter("postuser");

		List<Video> listVideo = vDAO.searchVideoProductive(email);
		request.setAttribute("postuser", postuser);
		request.setAttribute("listVideo", listVideo);
		RequestDispatcher dispatcher = request.getRequestDispatcher("rootUserSearchResult.jsp");
		dispatcher.forward(request, response);

	}
	
	private void listFavorite(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {



		String email = request.getParameter("postuser");
		
		String postuser = request.getParameter("postuser");


		List<IsFavorite> listFavorite = iDAO.getFavorite(email);
		request.setAttribute("postuser", postuser);
		request.setAttribute("listFavorite", listFavorite);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listFavorite.jsp");
		dispatcher.forward(request, response);

	}
	
	
	private void rootListFavorite(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {



		String email = request.getParameter("user");
		
		String postuser = request.getParameter("postuser");


		List<IsFavorite> listFavorite = iDAO.getFavorite(email);
		request.setAttribute("postuser", postuser);
		request.setAttribute("email", email);

		request.setAttribute("listFavorite", listFavorite);
		RequestDispatcher dispatcher = request.getRequestDispatcher("rootListFavorite.jsp");
		dispatcher.forward(request, response);

	}

	private void searchTags(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {


		String tags = request.getParameter("tags");

		String postuser = request.getParameter("postuser");

		List<Video> listVideo = vDAO.getTags(tags);
		request.setAttribute("postuser", postuser);
		request.setAttribute("listVideo", listVideo);
		RequestDispatcher dispatcher = request.getRequestDispatcher("SearchResultTags.jsp");
		dispatcher.forward(request, response);

	}

	private void listAllUser(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		List<YouTubeUser> listUser = userDAO.listAllUser();
		request.setAttribute("listUser", listUser);

		String postuser = request.getParameter("postuser");
		request.setAttribute("postuser", postuser);

			RequestDispatcher dispatcher = request.getRequestDispatcher("CommonFavoriteComedian.jsp");
			dispatcher.forward(request, response);


	}

	private void uploadVideo(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {

		List<Comedian> listComedian = cDAO.listAllComedian();
		request.setAttribute("listComedian", listComedian);

		String postuser = request.getParameter("postuser");
		request.setAttribute("postuser", postuser);

		if (vDAO.uploadNoMoreThanFive(postuser))

		{
			RequestDispatcher dispatcher = request.getRequestDispatcher("NoMoreThanFiveUpload.jsp");
			dispatcher.forward(request, response);

		}

		else {

			RequestDispatcher dispatcher = request.getRequestDispatcher("upload.jsp");
			dispatcher.forward(request, response);

		}

	}

}