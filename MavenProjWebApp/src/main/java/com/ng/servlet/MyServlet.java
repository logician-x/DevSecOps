package com.ng.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/servletPage") 
public class MyServlet extends HttpServlet {
		
	
			@Override
			protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
					resp.setContentType("text/html");
					PrintWriter pt = resp.getWriter();
					pt.println("Hello welcome to this servlet page");
					pt.println("<a href='index.html'>Go to Home page</a>");
			}
			
			@Override
			protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
						doGet(req,resp);
			}
	
}
