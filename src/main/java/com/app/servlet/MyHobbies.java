package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class MyHobbies extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=utf-8;");
		
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("memberName");
		String hobby = request.getParameter("memberHobby");
		
		String[] checkedHobby = request.getParameterValues("hobby");
		
		out.print("이름 : " + name + " ");
		out.print("취미 : " + hobby + " ");
		
		for(int i = 0; i < checkedHobby.length; i++) {
			out.print(checkedHobby[i]);
		}
		
		out.close();
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
