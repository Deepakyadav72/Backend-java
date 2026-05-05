package Deepak;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/include_2")
public class include_2 extends HttpServlet {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		String Message=(String) request.getAttribute("Msg");
		
		
		pw.println("<h2>this is second servelet<h2> "+"<br>");
		pw.println("Message access:" +Message);
		
		
		System.out.println("message on console:"+request.getAttribute("Msg"));
		pw.println("include mechanism has been excecute succsedfully");
		
	}

	

}
