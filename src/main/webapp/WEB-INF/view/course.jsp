<%@ page import="com.mdwiary.gradingsystem.dto.StudentCourseDTO" %>
<%@ page import="com.mdwiary.gradingsystem.dto.CourseStatisticsDTO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>

<html>

<head>
    <title>Student Grading System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-1BmE4kWBq78iYhFldvKuhfTAU6auU8tT94WrHftjDbrCEXSU1oBoqyl2QvZ6jIW3" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-ka7Sk0Gln4gmtz2MlQnikT1wXgYsOg+OMhuP+IlRH9sENBO0LRn5q+8nbTov4+1p"
            crossorigin="anonymous"></script>

    <style>
        .center {
            position: absolute;
            left: 50%;
            top: 30%;
            -webkit-transform: translate(-50%, -50%);
            transform: translate(-50%, -50%);
        }
    </style>
</head>

<body>
<%CourseStatisticsDTO courseSt = (CourseStatisticsDTO) request.getAttribute("courseSt"); %>
<nav class="navbar navbar-dark bg-dark">
    <div class="container-fluid">
        <span class="navbar-brand mb-0 h1">Students Grading System</span>
        <button class="btn btn-secondary">Logout</button>
    </div>
</nav>
<div class="center shadow p-5 w-50">
    <div class="p-3 bg-secondary rounded">
        <h3 class="display-6 text-light"><%=courseSt.getNumber() + " " + courseSt.getName()%></h3>
    </div>
    <table class="table table-light table-striped">
        <tbody>
        <tr>
            <th class="h5">Course Average</th>
            <td class="h5"><%=courseSt.getGradesAvg()%> / 100</td>
        </tr>
        <tr>
            <th class="h5">Course Median</th>
            <td class="h5"><%=courseSt.getMedian()%> / 100</td>
        </tr>
        <tr>
            <th class="h5">Highest Mark</th>
            <td class="h5"><%=courseSt.getHighestMark()%> / 100</td>
        </tr>
        <tr>
            <th class="h5">Lowest Mark</th>
            <td class="h5"><%=courseSt.getLowestMark()%> / 100</td>
        </tr>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">Return to home</a>

</div>
</body>

</html>
