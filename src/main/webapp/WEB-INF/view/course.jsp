<%@include file="../layout/header.jsp"%>
<%@ page import="com.mdwiary.gradingsystem.dto.CourseSummaryDTO" %>

<%CourseSummaryDTO courseSummary = (CourseSummaryDTO) request.getAttribute("courseSummary"); %>

<body>
<%@include file="../layout/navbar.jsp"%>
<div class="center shadow p-5 w-50">
    <div class="p-3 bg-secondary rounded">
        <h3 class="display-6 text-light"><%=courseSummary.getCourseNumber() + " " + courseSummary.getCourseName()%></h3>
    </div>
    <table class="table table-light table-striped">
        <tbody>
        <tr>
            <th class="h5">Course Average</th>
            <td class="h5"><%=String.format("%.1f", courseSummary.getAverage())%> / 100</td>
        </tr>
        <tr>
            <th class="h5">Course Median</th>
            <td class="h5"><%=String.format("%.1f", courseSummary.getMedian())%> / 100</td>
        </tr>
        <tr>
            <th class="h5">Highest Mark</th>
            <td class="h5"><%=String.format("%.1f", courseSummary.getHighestMark())%> / 100</td>
        </tr>
        <tr>
            <th class="h5">Lowest Mark</th>
            <td class="h5"><%=String.format("%.1f", courseSummary.getLowestMark())%> / 100</td>
        </tr>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Return to home</a>

</div>
</body>

</html>
