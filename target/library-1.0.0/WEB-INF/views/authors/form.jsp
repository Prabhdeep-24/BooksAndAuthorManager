<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${formTitle} — Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="navbar-brand">&#128218; Library Management</span>
    <ul class="navbar-links">
        <li><a href="${pageContext.request.contextPath}/books/catalog">Catalog</a></li>
        <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
        <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
    </ul>
</nav>

<div class="container">
    <div class="form-card">

        <div class="page-header">
            <h1 class="page-title">${formTitle}</h1>
        </div>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">&#9888; ${errorMessage}</div>
        </c:if>

        <div class="card">
            <div class="card-header">${formTitle}</div>
            <div class="card-body">

                <c:choose>
                    <c:when test="${author.id != null}">
                        <form:form method="post"
                                   action="${pageContext.request.contextPath}/authors/update/${author.id}"
                                   modelAttribute="author">
                    </c:when>
                    <c:otherwise>
                        <form:form method="post"
                                   action="${pageContext.request.contextPath}/authors"
                                   modelAttribute="author">
                    </c:otherwise>
                </c:choose>

                    <div class="form-group">
                        <label class="form-label" for="name">Full Name *</label>
                        <form:input path="name" id="name" cssClass="form-control"
                                    placeholder="e.g. Jane Austen" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="name" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="email">Email *</label>
                        <form:input path="email" id="email" type="email" cssClass="form-control"
                                    placeholder="e.g. author@example.com" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="email" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="birthYear">Birth Year *</label>
                        <form:input path="birthYear" id="birthYear" type="number"
                                    cssClass="form-control" placeholder="e.g. 1950"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="birthYear" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="nationality">Nationality *</label>
                        <form:input path="nationality" id="nationality" cssClass="form-control"
                                    placeholder="e.g. British" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="nationality" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn btn-success">
                            <c:choose>
                                <c:when test="${author.id != null}">Save Changes</c:when>
                                <c:otherwise>Add Author</c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
                    </div>

                </form:form>
            </div>
        </div>
    </div>
</div>

<div class="footer">Library Management System &copy; 2024</div>
</body>
</html>
