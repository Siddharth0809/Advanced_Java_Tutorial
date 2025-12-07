package example.servlet;

import jakarta.servlet.RequestDispatcher;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.jdbc.DaoInterface;
import example.jdbc.Student;
import example.jdbc.StudentDao;


@WebServlet("/doSearch")
public class SearchStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String student_id = request.getParameter("studentId");
		int studentId = Integer.parseInt(student_id);
		
		DaoInterface<Student, Integer> daoRef = new StudentDao();
		Student foundStudent = daoRef.getOne(studentId);
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		RequestDispatcher dispatcher = null;
		
		if(foundStudent != null) {
			//send this student to the next servlet: DisplayStudentServlet(doDisplay)
//			out.println("Student Found!");
			//obtaining RequestDispatcher for the next Servlet : doDisplay
			dispatcher = request.getRequestDispatcher("doDisplay");
			//Attaching the foundStudent to the Existing Request
			request.setAttribute("currentStudent", foundStudent);
			//forwarding the request
			dispatcher.forward(request, response);
		}
		else {
			out.println("<h2>Student with given ID does not Exist , please try Again!<h2>");
			//redirect the control to search_student.html page and display some appropriate message
			//obtaining RequestDispatcher for the previous HTML Servlet : search_student.html
			dispatcher = request.getRequestDispatcher("search_student.html");
			dispatcher.include(request, response);
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
