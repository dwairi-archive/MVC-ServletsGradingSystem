<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
            top: 40%;
            -webkit-transform: translate(-50%, -50%);
            transform: translate(-50%, -50%);
        }
    </style>
</head>

<body>
<section class="container">
    <div class="row p-5 bg-light rounded shadow d-flex justify-content-center align-items-center w-25 center">
        <h2 class="display-6">Login</h2>

        <h2 class="text-center mb-5">Students Grading System</h2>
        <c:if test="${requestScope.get('error') != null}">
            <div class="alert alert-danger" role="alert">
                <%=request.getAttribute("error")%>
            </div>
        </c:if>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-group">
                <label for="stdNum">Student Number</label>
                <input class="form-control" id="stdNum" name="stdName" type="text" />
            </div>
            <div class="form-group mt-4">
                <label for="stdPass">Password</label>
                <input class="form-control" id="stdPass" name="stdPass" type="password" />
            </div>
            <button type="submit" class="btn btn-primary mt-4 w-100">Login</button>
        </form>
    </div>
</section>
</body>

</html>