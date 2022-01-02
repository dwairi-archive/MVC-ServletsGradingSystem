package com.mdwiary.gradingsystem.controller;

import com.mdwiary.gradingsystem.dto.StudentDTO;
import com.mdwiary.gradingsystem.service.StudentCourseService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/home")
public class HomeController extends HttpServlet {

    private final StudentCourseService studentCourseService;

    public HomeController() {
        this.studentCourseService = new StudentCourseService();
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        StudentDTO student = (StudentDTO) session.getAttribute("student");
        try {
            session.setAttribute("courses", studentCourseService.findAllCourses(student.getNumber()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.getRequestDispatcher("/WEB-INF/view/home.jsp").forward(req, resp);
    }

}
