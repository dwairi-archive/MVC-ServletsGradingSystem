package com.mdwiary.gradingsystem.controller;

import com.mdwiary.gradingsystem.config.AppConfig;
import com.mdwiary.gradingsystem.dto.StudentDTO;
import com.mdwiary.gradingsystem.service.CourseRegistrationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/home")
public class HomeController extends HttpServlet {

    private CourseRegistrationService courseRegistrationService;

    @Override
    public void init() {
        this.courseRegistrationService = AppConfig.courseRegistrationService();
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        StudentDTO student = (StudentDTO) session.getAttribute("student");
        session.setAttribute("courses", courseRegistrationService.findAllByStudentNumber(student.getNumber()));
        req.getRequestDispatcher("/WEB-INF/view/home.jsp").forward(req, resp);
    }

}
