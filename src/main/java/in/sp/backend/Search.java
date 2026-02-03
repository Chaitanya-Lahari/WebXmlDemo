package in.sp.backend;
import jakarta.servlet.ServletException;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/search")
public class Search extends HttpServlet {
	@Override
	  protected void service(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException{
		
		String mySearch=req.getParameter("search");
		//res.sendRedirect("http://www.google.com");
		res.sendRedirect("http://www.google.com/search?q="+mySearch);
}
}
