<%@include file="../layout/header.jsp"%>
<body>
<section class="container">
    <div class="row p-5 bg-light rounded shadow d-flex justify-content-center align-items-center w-25 center" style="min-width: 400px">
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