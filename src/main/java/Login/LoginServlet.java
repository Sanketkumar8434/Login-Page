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
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logindb", "root", "sanket123");
		} 
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String s1 = request.getParameter("uname");
		String s2 = request.getParameter("pname");
		PrintWriter pw = response.getWriter();
		 pw.println("<html>");
	        pw.println("<head><title>Login Result</title>");
	        pw.println("<style>");
	        pw.println("body {");
	        pw.println("  background: linear-gradient(135deg, #4e54c8, #8f94fb);");
	        pw.println("  font-family: 'Segoe UI', sans-serif;");
	        pw.println("  margin: 0;");
	        pw.println("  padding: 0;");
	        pw.println("  display: flex;");
	        pw.println("  justify-content: center;");
	        pw.println("  align-items: center;");
	        pw.println("  height: 100vh;");
	        pw.println("  color: white;");
	        pw.println("}");
	        pw.println(".card {");
	        pw.println("  background: rgba(0, 0, 0, 0.7);");
	        pw.println("  padding: 30px 40px;");
	        pw.println("  border-radius: 12px;");
	        pw.println("  text-align: center;");
	        pw.println("  box-shadow: 0 0 20px rgba(0, 0, 0, 0.3);");
	        pw.println("}");
	        pw.println("a { color: #00ffff; text-decoration: none; font-weight: bold; }");
	        pw.println("a:hover { text-decoration: underline; }");
	        pw.println("</style>");
	        pw.println("</head>");
	        
	        pw.println("<body>");
	        pw.println("<div class='card'>");
		try {
			PreparedStatement pstmt = conn.prepareStatement("select * from userdb WHERE uname = ? AND pname = ?");
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
			ResultSet rs = pstmt.executeQuery();
			
			 
			if(rs.next())
			{
				pw.println("<h1>Welcome, " + rs.getString("fname") + "!</h1>");
	            pw.println("<p>You have logged in successfully.</p>");
	            
			}
			else
			{
				pw.println("<h1>Login Failed</h1>");
	            pw.println("<p>Invalid Username or Password</p>");
	            pw.println("<p><a href='login.html'>Try Again</a></p>");
	            
			}
			pw.println("</div>");
	        pw.println("</body></html>");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
