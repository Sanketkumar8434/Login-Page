package Login;

import java.sql.*;
import java.io.*;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class RegServlet
 */
@WebServlet("/reg")
public class RegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
    Connection conn;
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logindb","root","sanket123");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		try
		{
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try 
		{
			String s1 = request.getParameter("fname");
			String s2 = request.getParameter("lname");
			String s3 = request.getParameter("uname");
			String s4 = request.getParameter("pname");
			PreparedStatement pstmt = conn.prepareStatement("insert into userdb values(?, ?, ?, ?)");
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
			pstmt.setString(3, s3);
			pstmt.setString(4, s4);
			pstmt.executeUpdate();
			PrintWriter pw = response.getWriter();
			pw.println("<html>");
			pw.println("<head><title>Registration Success</title>");
			pw.println("<style>");
			pw.println("body { background: linear-gradient(to right, #00b09b, #96c93d); color: #fff; font-family: Arial, sans-serif; text-align: center; padding-top: 100px; }");
			pw.println("h1 { font-size: 30px; margin-bottom: 30px; }");
			pw.println("a { display: inline-block; padding: 10px 20px; background-color: #fff; color: #2d3436; text-decoration: none; font-weight: bold; border-radius: 8px; transition: 0.3s; }");
			pw.println("a:hover { background-color: #2d3436; color: #fff; }");
			pw.println("</style></head>");

			pw.println("<body>");
			pw.println("<h1>You have registered successfully.</h1>");
			pw.println("<a href='login.html'>Go to Login</a>");
			pw.println("</body></html>");




		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}

}
