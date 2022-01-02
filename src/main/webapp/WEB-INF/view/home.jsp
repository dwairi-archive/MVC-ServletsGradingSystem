<%@ page import="com.mdwiary.gradingsystem.dto.StudentDTO" %>
<%@ page import="java.util.List" %>
<%@ page import="com.mdwiary.gradingsystem.domain.Course" %>
<%@ page import="com.mdwiary.gradingsystem.dto.StudentCourseDTO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<% StudentDTO student = (StudentDTO) request.getSession().getAttribute("student");%>

<!DOCTYPE html>
<html>

<head>
    <title>Student Grading System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-1BmE4kWBq78iYhFldvKuhfTAU6auU8tT94WrHftjDbrCEXSU1oBoqyl2QvZ6jIW3" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-ka7Sk0Gln4gmtz2MlQnikT1wXgYsOg+OMhuP+IlRH9sENBO0LRn5q+8nbTov4+1p"
            crossorigin="anonymous"></script>
</head>

<body>
<nav class="navbar navbar-dark bg-dark">
    <div class="container-fluid">
        <span class="navbar-brand mb-0 h1">Students Grading System</span>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Logout</a>
    </div>
</nav>
<section class="container">
    <div class="row mt-5 bg-light p-5 shadow">
        <div class="col-md-4">
            <div class="card" style="width: 20rem;">
                <img src="https://cutewallpaper.org/22/anime-profile-picture-wallpapers/3005126266.jpg"
                     class="card-img-top" alt="...">
                <div class="card-body">
                    <h5 class="card-title text-center"><%= student.getFirstname() + " " + student.getLastName()%></h5>
                    <div class="card">
                        <ul class="list-group list-group-flush">
                            <li class="list-group-item"><strong>ID: </strong><%=student.getNumber()%></li>
                            <li class="list-group-item"><strong>Major: </strong> Computer Science</li>
                            <li class="list-group-item"><strong>Level: </strong> 4</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <div class="col-8 d-flex align-items-center">
            <div class="w-100">
                <h1 class="display-5 text-center">Registered Courses</h1>
                <table class="table table-secondary table-hover mt-4">
                    <thead>
                    <tr class="table-dark">
                        <th scope="col">Course Number</th>
                        <th scope="col">Course Name</th>
                        <th scope="col">Final Grade</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="course" items="${sessionScope.get('courses')}">
                        <tr onclick="window.location='${pageContext.request.contextPath}/course?id=${course.courseNumber}'">
                            <th scope="row">${course.courseNumber}</th>
                            <td>${course.courseName}</td>
                            <td>${course.grade}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>

    </div>
</section>
</body>

</html>
