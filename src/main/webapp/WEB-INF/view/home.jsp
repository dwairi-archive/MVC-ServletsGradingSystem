<%@include file="../layout/header.jsp"%>
<%@ page import="com.mdwiary.gradingsystem.dto.StudentDTO" %>
<% StudentDTO student = (StudentDTO) request.getSession().getAttribute("student");%>
<body>
<%@include file="../layout/navbar.jsp"%>
<section class="container">
    <div class="row mt-5 bg-light p-5 shadow">
        <div class="col-xl-5 col-lg-6 d-flex align-items-center justify-content-center">
            <div class="card w-75 mb-4">
                <img src='<%=student.getPictureLink()%>' class="card-img-top" alt="...">
                <div class="card-body">
                    <h5 class="card-title text-center"><%= student.getFirstname() + " " + student.getLastname()%></h5>
                    <div class="card">
                        <ul class="list-group list-group-flush">
                            <li class="list-group-item"><strong>ID: </strong><%=student.getNumber()%></li>
                            <li class="list-group-item"><strong>Email: </strong><%=student.getEmail()%></li>
                            <li class="list-group-item"><strong>Major: </strong> <%=student.getMajor()%></li>
                            <li class="list-group-item"><strong>Level: </strong> <%=student.getLevel()%></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <div class="col-xl-7  col-lg-6 d-flex align-items-center">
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
