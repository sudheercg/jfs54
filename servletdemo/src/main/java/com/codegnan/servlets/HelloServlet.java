package com.codegnan.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet{

	@Override
	public void doGet(HttpServletRequest request, 
			          HttpServletResponse response) throws IOException {
		
		// tell the browser what type of content we are sending
          response.setContentType("text/html");
          
          //Get the PrintWriter object
          PrintWriter writer = response.getWriter();
          
          writer.println("<h1>Hello from  doGet() method </h1>");
          writer.println("<p>This response came from HelloServ;et</p>");
	}
	
}
