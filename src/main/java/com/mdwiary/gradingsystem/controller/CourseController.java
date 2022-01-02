package com.mdwiary.gradingsystem.controller;

import com.mdwiary.gradingsystem.dto.CourseStatisticsDTO;
import com.mdwiary.gradingsystem.service.StudentCourseService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/course")
public class CourseController extends HttpServlet {

    private final StudentCourseService studentCourseService;

    public CourseController() {
        this.studentCourseService = new StudentCourseService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String courseNumber = req.getParameter("id");
        if (courseNumber == null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        try {
            CourseStatisticsDTO courseSt = studentCourseService.getCourseStatistics(courseNumber);
            if (courseSt != null) {
                req.setAttribute("courseSt", courseSt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.getRequestDispatcher("WEB-INF/view/course.jsp").forward(req, resp);
    }
}
