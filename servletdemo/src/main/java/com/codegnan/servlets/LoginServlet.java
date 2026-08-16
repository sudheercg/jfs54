package com.codegnan.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String username = request.getParameter("username");
		String password = request.getParameter("password");

		PrintWriter writer = response.getWriter();

		// compare the recieved username with "admin"
		// compare the recieved password with "admin123"
		if ("admin".equals(username) && "admin123".equals(password)) {
			// redirect user to DashBoardServlet
			response.sendRedirect("dashboard");
		} else {
			response.sendRedirect("login.html");
			//writer.println("Invalid Credentials");
		}
	}

}
