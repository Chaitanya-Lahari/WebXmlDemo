package in.sp.backend;

import java.io.IOException;

import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/aaa")
public class Server extends HttpServlet{
	    @Override
		protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException{
			String myEmail=req.getParameter("email");
			String myPass=req.getParameter("pass");
		
			if("chaitu@gmail.com".equals(myEmail) && "chaitu@412".equals(myPass)) {
				HttpSession session = req.getSession();
			     session.setAttribute("name_key","Chaitanya");
			    
				RequestDispatcher rd=req.getRequestDispatcher("/HttpProfile.jsp");
				rd.forward(req,res);
			}
			else 
			{
				res.setContentType("text/html");
				PrintWriter out=res.getWriter();
				out.print("<h3 style= 'color:pink'> email and passwors was not matched </h3>");
				RequestDispatcher rd=req.getRequestDispatcher("/HttpServer.html");
				rd.include(req,res);
			}
		}
	}


