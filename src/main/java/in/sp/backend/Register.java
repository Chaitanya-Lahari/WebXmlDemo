package in.sp.backend;
import java.io.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/service")
public class Register extends HttpServlet {
@Override
  protected void service(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException{
	String email=(String)req.getParameter("name1");
	String pass=(String)req.getParameter("pass1");
	if(email.equals("chaitanya@gmail.com") && pass.equals("chaitu2412")) {
		System.out.println("Success");
	}else {
		System.out.println("failed");
	}
}
}
