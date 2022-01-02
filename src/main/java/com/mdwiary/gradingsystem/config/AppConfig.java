package com.mdwiary.gradingsystem.config;

import com.mdwiary.gradingsystem.repository.CourseRegistrationRepository;
import com.mdwiary.gradingsystem.repository.CourseRepository;
import com.mdwiary.gradingsystem.repository.StudentRepository;
import com.mdwiary.gradingsystem.service.CourseRegistrationService;
import com.mdwiary.gradingsystem.service.CourseService;
import com.mdwiary.gradingsystem.service.LoginService;
import com.mdwiary.gradingsystem.service.StudentService;
import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.sql.SQLException;

public class AppConfig {

    public static DataSource dataSource() {
        MysqlDataSource dataSource = new MysqlDataSource();
        dataSource.setServerName("localhost");
        dataSource.setDatabaseName("grading_system");
        dataSource.setUser("root");
        dataSource.setPassword("");
        try {
            dataSource.setUseSSL(false);
            dataSource.setAllowPublicKeyRetrieval(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dataSource;
    }

    public static StudentRepository studentRepository() {
        return new StudentRepository(dataSource());
    }

    public static CourseRepository courseRepository() {
        return new CourseRepository(dataSource());
    }

    public static CourseRegistrationRepository courseRegistrationRepository() {
        return new CourseRegistrationRepository(dataSource(), studentRepository(), courseRepository());
    }

    public static StudentService studentService() {
        return new StudentService(studentRepository());
    }

    public static LoginService loginService() {
        return new LoginService(studentRepository());
    }

    public static CourseService courseService() {
        return new CourseService(courseRepository());
    }

    public static CourseRegistrationService courseRegistrationService() {
        return new CourseRegistrationService(courseRegistrationRepository(), courseService());
    }
}
