package servletproj.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/m")
public class Multiplication extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String x=req.getParameter("v1");
	String y=req.getParameter("v2");
	int ca=Integer.parseInt(x);
	int cb=Integer.parseInt(y);
	System.out.println(ca*cb);
	//resp.getWriter().print(ca*cb);
	}
	
}
