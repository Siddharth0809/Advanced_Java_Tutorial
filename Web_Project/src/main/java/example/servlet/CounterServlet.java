package example.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/doCount")
public class CounterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		//Obtaining a Session for the current client or user
		HttpSession session = request.getSession();
		//check the session is newly created or not
		int countValue = 0;
		if(session.isNew()) {
			countValue = 1;
		}
		else {
			//obtaining he previous countValue from the Existing Session
			Object obj = session.getAttribute("currentCount");
			Integer previousCount = (Integer) obj;
			//Incrementing the count by 1 and storing it into the session
			countValue=previousCount+1;
				
		}
		//Attaching the count value to the session
		session.setAttribute("currentCount", countValue);
		//Displaying the count value using the response 
		out.println("<h2> Hit Count " + countValue + "<h2/>");
		//Redirecting the control to HTML page counter.html
		RequestDispatcher dispatcher = request.getRequestDispatcher("counter.html");
		dispatcher.include(request, response);
	}	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
