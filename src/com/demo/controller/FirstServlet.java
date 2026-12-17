package com.demo.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.dao.StudentDao;
import com.demo.model.Student;

@WebServlet("/req1")
public class FirstServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("this is FirstServlet!!!");

		String b1 = req.getParameter("b1");
		if (b1.equalsIgnoreCase("add")) {
			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			String city = req.getParameter("city");
			double percentage = Double.parseDouble(req.getParameter("percentage"));

			Student s = new Student();
			
			s.setId(id);
			s.setName(name);
			s.setCity(city);
			s.setPercentage(percentage);
			int check = new StudentDao().insertStudent(s);
			if (check != 0) {
				req.setAttribute("msg", "Student added successfully!!!");
			} else {
				req.setAttribute("msg", "Student not added Successfully!!!");
			}

			req.getRequestDispatcher("index.jsp").forward(req, resp);

		} else if (b1.equalsIgnoreCase("delete")) {
			int id = Integer.parseInt(req.getParameter("id"));
			int check = new StudentDao().deleteStudentById(id);

			if (check != 0) {
				req.setAttribute("msg", "Student Deleted Successfully!!!");
			} else {
				req.setAttribute("msg", "Student not found");
			}
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}

		else if (b1.equalsIgnoreCase("display")) {
			int id = Integer.parseInt(req.getParameter("id"));
			Student s = new StudentDao().findStudentById(id);

			if (s == null) {
				req.setAttribute("msg", "Student not found");
				req.getRequestDispatcher("index.jsp").forward(req, resp);

			} else {
				req.setAttribute("student", s);
				req.getRequestDispatcher("showprofile.jsp").forward(req, resp);
			}

		} else if (b1.equalsIgnoreCase("update")) {
			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			String city = req.getParameter("city");
			double percentage = Double.parseDouble(req.getParameter("percentage"));

			Student s = new Student();

			s.setId(id);
			s.setName(name);
			s.setCity(city);
			s.setPercentage(percentage);

			req.setAttribute("msg", "Student updated successfully");
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}

	}
}
