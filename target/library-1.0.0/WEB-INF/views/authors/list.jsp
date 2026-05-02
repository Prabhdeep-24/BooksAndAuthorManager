<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Authors — Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="navbar-brand">&#128218; Library Management</span>
    <ul class="navbar-links">
        <li><a href="${pageContext.request.contextPath}/books/catalog">Catalog</a></li>
        <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
        <li><a href="${pageContext.request.contextPath}/authors" class="active">Authors</a></li>
        <li><a href="${pageContext.request.contextPath}/books/new">+ Add Book</a></li>
        <li><a href="${pageContext.request.contextPath}/authors/new">+ Add Author</a></li>
    </ul>
</nav>

<div class="container">

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">&#9888; ${errorMessage}</div>
    </c:if>

    <div class="page-header">
        <h1 class="page-title">Authors</h1>
        <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">+ Add New Author</a>
    </div>

    <div class="stats-row">
        <div class="stat-card">
            <span class="stat-label">Total Authors</span>
            <span class="stat-value">${authors.size()}</span>
        </div>
        <div class="stat-card">
            <span class="stat-label">Authors with Books</span>
            <span class="stat-value">${authorsWithBooks.size()}</span>
        </div>
    </div>

    <div class="card">
        <div class="card-header">Author Records</div>
        <div class="card-body" style="padding:0;">
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Birth Year</th>
                            <th>Nationality</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty authors}">
                                <tr>
                                    <td colspan="6" style="text-align:center; padding:2rem; color:#9ca3af;">
                                        No authors found. <a href="${pageContext.request.contextPath}/authors/new">Add one?</a>
                                    </td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="author" items="${authors}" varStatus="loop">
                                    <tr>
                                        <td>${loop.count}</td>
                                        <td><strong>${author.name}</strong></td>
                                        <td>${author.email}</td>
                                        <td>${author.birthYear}</td>
                                        <td><span class="badge badge-nationality">${author.nationality}</span></td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/authors/edit/${author.id}"
                                               class="btn btn-warning btn-sm">Edit</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- Authors With Books section (inner join result) -->
    <div style="margin-top:2rem;">
        <div class="card">
            <div class="card-header">Authors Who Have Published Books (Inner Join)</div>
            <div class="card-body" style="padding:0;">
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Name</th>
                                <th>Nationality</th>
                                <th>Email</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${empty authorsWithBooks}">
                                    <tr>
                                        <td colspan="4" style="text-align:center; padding:1.5rem; color:#9ca3af;">
                                            No authors with books yet.
                                        </td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="author" items="${authorsWithBooks}" varStatus="loop">
                                        <tr>
                                            <td>${loop.count}</td>
                                            <td><strong>${author.name}</strong></td>
                                            <td><span class="badge badge-nationality">${author.nationality}</span></td>
                                            <td>${author.email}</td>
                                        </tr>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

</div>

<div class="footer">Library Management System &copy; 2024</div>
</body>
</html>
