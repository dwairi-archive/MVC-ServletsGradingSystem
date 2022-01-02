package com.mdwiary.gradingsystem.repository;

import com.mdwiary.gradingsystem.domain.Student;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import static java.lang.Integer.parseInt;

@RequiredArgsConstructor
public class StudentRepository {

    private final DataSource dataSource;

    public Optional<Student> findByNumber(String number) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM student WHERE number = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, number);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return Optional.of(Student.builder()
                        .id(parseInt(resultSet.getString("id")))
                        .number(resultSet.getString("number"))
                        .firstname(resultSet.getString("firstname"))
                        .lastname(resultSet.getString("lastname"))
                        .email(resultSet.getString("email"))
                        .password(resultSet.getString("password"))
                        .major(resultSet.getString("major"))
                        .level(parseInt(resultSet.getString("level")))
                        .pictureLink(resultSet.getString("picture_link"))
                        .build());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public void save(Student student) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO student (firstname, lastname, number, password, email, major, level, picture_link) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, student.getFirstname());
            statement.setString(2, student.getLastname());
            statement.setString(3, student.getNumber());
            statement.setString(4, student.getPassword());
            statement.setString(5, student.getEmail());
            statement.setString(6, student.getMajor());
            statement.setString(7, Integer.toString(student.getLevel()));
            statement.setString(8, student.getPictureLink());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
