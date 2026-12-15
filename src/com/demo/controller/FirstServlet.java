package com.demo.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.dao.StudentDao;
import com.demo.model.Student;

public class FirstServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("this is FirstServlet!!!");

		String b1 = req.getParameter("b1");
		if (b1.equalsIgnoreCase("add")) {
			String id = req.getParameter("id");
			String name = req.getParameter("name");
			String city = req.getParameter("city");
			double percentage = Double.parseDouble(req.getParameter("percentage"));

			Student s = new Student();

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
			System.out.println(b1);
			List<Student> lstStudent = new StudentDao().displayAll();

			if (lstStudent.size() != 0) {
				req.setAttribute("lstStudent", lstStudent);
			} else {
				req.setAttribute("lstStudent", 0);
			}
			
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}

	}
}
