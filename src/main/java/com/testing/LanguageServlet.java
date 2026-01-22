package com.testing;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/LanguageServlet")
public class LanguageServlet extends HttpServlet {
		protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
			String[] language=request.getParameterValues("language");
			PrintWriter out=response.getWriter();
			if(language != null)
			for(String lan:language) {
				out.println(lan +" :languages");
			}
		}
	}