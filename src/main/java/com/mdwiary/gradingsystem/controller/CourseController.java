package com.mdwiary.gradingsystem.controller;

import com.mdwiary.gradingsystem.config.AppConfig;
import com.mdwiary.gradingsystem.dto.CourseSummaryDTO;
import com.mdwiary.gradingsystem.service.CourseRegistrationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/course")
public class CourseController extends HttpServlet {

    private CourseRegistrationService courseRegistrationService;

    @Override
    public void init() {
        this.courseRegistrationService = AppConfig.courseRegistrationService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String courseNumber = req.getParameter("id");

        if (courseNumber == null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }

        CourseSummaryDTO courseSummary = courseRegistrationService.findCourseSummary(courseNumber);

        if (courseSummary != null) {
            req.setAttribute("courseSummary", courseSummary);
        }

        req.getRequestDispatcher("WEB-INF/view/course.jsp").forward(req, resp);
    }
}
