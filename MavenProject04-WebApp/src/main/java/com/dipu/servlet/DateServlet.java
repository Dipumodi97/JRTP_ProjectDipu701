package com.dipu.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dateurl")
public class DateServlet extends HttpServlet{

	
	private static final long serialVersionUID = 1L;
	
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		// get PrintWriter
		PrintWriter pw = resp.getWriter();
		
		// set response content type 
		resp.setContentType("text/html");
		
		// write the business logic
		Date date = new Date();
		
		pw.println("<h1> Date and Time is :: "+date+" </h1>");
		
		// add home hyperlink
		pw.println("<br><a href='index.jsp'>home</a>");
		
		// close stream
		pw.close();
	}
	
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		super.doGet(req, resp);
	}

}
