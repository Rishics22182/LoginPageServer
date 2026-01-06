import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginPage extends HttpServlet {

	@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("login.html");
    }

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String username = request.getParameter("username");
	    String password = request.getParameter("password");

	    response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();

	    if (username != null && password != null &&
	        !username.trim().isEmpty() && !password.trim().isEmpty()) {

	        out.println("<html><body>");
	        out.println("<h2>Login Successful</h2>");
	        out.println("<p>Welcome, " + username + "!</p>");
	        out.println("</body></html>");
	    } else {
	        out.println("<html><body>");
	        out.println("<h2>Login Failed</h2>");
	        out.println("<p>Invalid username or password.</p>");
	        out.println("<a href='login.html'>Try again</a>");
	        out.println("</body></html>");
	    }
	}
}