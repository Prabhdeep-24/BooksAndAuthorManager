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
                    <c:when test="${book.id != null}">
                        <form:form method="post"
                                   action="${pageContext.request.contextPath}/books/update/${book.id}"
                                   modelAttribute="book">
                    </c:when>
                    <c:otherwise>
                        <form:form method="post"
                                   action="${pageContext.request.contextPath}/books"
                                   modelAttribute="book">
                    </c:otherwise>
                </c:choose>

                    <div class="form-group">
                        <label class="form-label" for="title">Title *</label>
                        <form:input path="title" id="title" cssClass="form-control"
                                    placeholder="e.g. The Great Gatsby" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="title" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="genre">Genre *</label>
                        <form:input path="genre" id="genre" cssClass="form-control"
                                    placeholder="e.g. Fiction" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="genre" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="publishedYear">Published Year *</label>
                        <form:input path="publishedYear" id="publishedYear" type="number"
                                    cssClass="form-control" placeholder="e.g. 1925"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="publishedYear" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="isbn">ISBN *</label>
                        <form:input path="isbn" id="isbn" cssClass="form-control"
                                    placeholder="e.g. 978-0-06-112008-4" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="isbn" cssClass="invalid-feedback" element="div"/>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="authorId">Author *</label>
                        <select name="authorId" id="authorId" class="form-control">
                            <option value="">-- Select Author --</option>
                            <c:forEach var="a" items="${authors}">
                                <option value="${a.id}"
                                    <c:if test="${a.id == selectedAuthorId}">selected</c:if>>
                                    ${a.name} (${a.nationality})
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn btn-success">
                            <c:choose>
                                <c:when test="${book.id != null}">Save Changes</c:when>
                                <c:otherwise>Add Book</c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/books/catalog" class="btn btn-secondary">Cancel</a>
                    </div>

                </form:form>
            </div>
        </div>
    </div>
</div>

<div class="footer">Library Management System &copy; 2024</div>
</body>
</html>
