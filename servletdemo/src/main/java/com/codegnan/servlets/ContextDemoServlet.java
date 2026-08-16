package com.codegnan.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ContextDemoServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		//get the ServletContext by calling getServletContext()
		ServletContext context = getServletContext();
		String company = context.getInitParameter("companyName");
		String supportEmail = context.getInitParameter("supportEmail");
		
		//get the SerbvletConfig Object
		ServletConfig config = getServletConfig();
		String department = config.getInitParameter("department");
		String location =   config.getInitParameter("location");
		
		PrintWriter writer = response.getWriter();
		writer.println("*******ServletContext Parameters***********");
		writer.println();
		writer.println("Company Name: " + company);
		writer.println("Support Email: " + supportEmail);
		
		writer.println("*******ServletConfig Parameters***********");
		writer.println(department);
		writer.println(location);
	}

}
