package example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.jdbc.Student;

/**
 * Servlet implementation class DisplayStudentServlet
 */
@WebServlet("/doDisplay")
public class DisplayStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		//Retrieving the attribute : currentStudent from the incomeing request
		Object obj = request.getAttribute("currentStudent");
		Student std = (Student)obj;
		String name = std.getName();
		String city = std.getCity();
		out.println("<div style='width:400px; margin:50px auto; padding:20px; "
		        + "background:#fff; border-radius:10px; box-shadow:0 0 10px rgba(0,0,0,0.2); "
		        + "font-family:Arial; text-align:center;'>");

		out.println("<h2 style='color:#d10056;'>Student Details</h2>");
		out.println("<hr style='width:80%; margin-bottom:20px;'>");

		out.println("<p style='font-size:18px;'><b>Name:</b> " + name + "</p>");
		out.println("<p style='font-size:18px;'><b>City:</b> " + city + "</p>");

		out.println("</div>");

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
