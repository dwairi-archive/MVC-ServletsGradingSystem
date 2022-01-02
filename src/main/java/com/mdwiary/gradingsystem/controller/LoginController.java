package com.mdwiary.gradingsystem.controller;

import com.mdwiary.gradingsystem.dto.StudentDTO;
import com.mdwiary.gradingsystem.service.LoginService;
import com.mdwiary.gradingsystem.service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    private final LoginService loginService;
    private final StudentService studentService;

    public LoginController() {
        this.loginService = new LoginService();
        this.studentService = new StudentService();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String number = req.getParameter("stdName");
        String password = req.getParameter("stdPass");
        if (loginService.authenticate(number, password)) {
            StudentDTO student = studentService.findById(number);
            req.getSession().setAttribute("student", student);
            resp.sendRedirect(req.getContextPath() + "/home");
            //req.getRequestDispatcher("/WEB-INF/view/home.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Invalid Credentials");
            req.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(req, resp);
    }
}
