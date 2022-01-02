package com.mdwiary.gradingsystem.controller;

import com.mdwiary.gradingsystem.config.AppConfig;
import com.mdwiary.gradingsystem.dto.StudentDTO;
import com.mdwiary.gradingsystem.mapper.StudentMapper;
import com.mdwiary.gradingsystem.service.LoginService;
import com.mdwiary.gradingsystem.service.StudentService;
import lombok.RequiredArgsConstructor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    private LoginService loginService;
    private StudentService studentService;

    @Override
    public void init() {
        this.loginService = AppConfig.loginService();
        this.studentService = AppConfig.studentService();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String number = req.getParameter("stdName");
        String password = req.getParameter("stdPass");
        if (loginService.authenticate(number, password)) {
            StudentDTO student = StudentMapper.INSTANCE.toStudentDTO(studentService.findByNumber(number));
            req.getSession().setAttribute("student", student);
            resp.sendRedirect(req.getContextPath() + "/home");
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
