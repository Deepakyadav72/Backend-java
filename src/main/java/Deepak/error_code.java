package Deepak;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.*;


@WebServlet("/error_code")
public class error_code extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	response.setContentType("text/html");
	PrintWriter pw=response.getWriter();
	
	
	String name=request.getParameter("username");
	String useragent=request.getHeader("User-agent");
	String ip=request.getRemoteAddr();
	String method=request.getMethod();
	
	if(name==null) {
		response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Bad request");
		
	}
	if(!name.equalsIgnoreCase("admin")) {
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED,"only admin allow");
		return;
	}
		
		response.setHeader("Name", "username");
		response.setHeader("refress", "5");
		System.out.println("Error codes Executes");
		
		
		pw.println("<h1>error code and header execute successfull</h1>");
		pw.println("<h2>Name:"+"<br>");
		pw.println("<h2>Browser-agent:</h2>"+useragent+"<br>");
		pw.println("<h2>Ip Address:</h2>"+ip+"<br>");
		pw.println("<h2>method:</h2>"+method+"<br>");
		
		
		
	}
	}

	

