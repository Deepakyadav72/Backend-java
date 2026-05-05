package Deepak;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Forward_2")
public class Forward_2 extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		 System.out.println("Forward mechanism Execute");
		 pw.println("<h1>Forward mechanism has been excecute</h1>");
		 pw.println("<h2>this is second servlet</h2>");
		 
		
	}

	

}
