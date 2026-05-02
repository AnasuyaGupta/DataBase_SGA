<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Employee</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <h2>Edit Employee</h2>
    
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <form:form action="/employees/update" modelAttribute="employee" method="post" cssClass="mt-4">
        <form:hidden path="id"/>
        
        <div class="mb-3">
            <label for="name" class="form-label">Name</label>
            <form:input path="name" id="name" cssClass="form-control" required="required"/>
            <form:errors path="name" cssClass="text-danger" />
        </div>
        
        <div class="mb-3">
            <label for="email" class="form-label">Email</label>
            <form:input path="email" id="email" type="email" cssClass="form-control" required="required"/>
            <form:errors path="email" cssClass="text-danger" />
        </div>
        
        <div class="mb-3">
            <label for="salary" class="form-label">Salary</label>
            <form:input path="salary" id="salary" type="number" step="0.01" cssClass="form-control" required="required"/>
            <form:errors path="salary" cssClass="text-danger" />
        </div>
        
        <div class="mb-3">
            <label for="department" class="form-label">Department</label>
            <form:select path="department.id" id="department" cssClass="form-select">
                <form:option value="" label="-- Select Department --"/>
                <form:options items="${departments}" itemValue="id" itemLabel="name"/>
            </form:select>
        </div>
        
        <button type="submit" class="btn btn-warning">Update Employee</button>
        <a href="/employees" class="btn btn-secondary">Back to List</a>
    </form:form>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
