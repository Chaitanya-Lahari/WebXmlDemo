package in.sp.backend;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/dispatcher")

public class RequstDispatcher extends HttpServlet {
	 protected void service(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException{
			
			String myemail=req.getParameter("email");
			String pass=req.getParameter("pass1");
			if(myemail.equals("chaitu@gmail.com")&& pass.equals("pass@123")) {
				req.setAttribute("name","chaitu");
				RequestDispatcher rd =req.getRequestDispatcher("/profile.jsp");
				rd.forward(req, res);
			}else {
				RequestDispatcher rd =req.getRequestDispatcher("/index.html");
				rd.forward(req, res);
			}
}
}
