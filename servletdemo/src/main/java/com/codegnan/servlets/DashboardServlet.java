package com.codegnan.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
	
	
	public void doGet(HttpServletRequest request, HttpServletResponse response ) throws IOException {
		
		response.setContentType("text/html");
		
		PrintWriter writer = response.getWriter();
		writer.println("You are successfully logged in. Please view the DashBoard");
	}

}
