<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books — Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="navbar-brand">&#128218; Library Management</span>
    <ul class="navbar-links">
        <li><a href="${pageContext.request.contextPath}/books/catalog">Catalog</a></li>
        <li><a href="${pageContext.request.contextPath}/books" class="active">Books</a></li>
        <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
        <li><a href="${pageContext.request.contextPath}/books/new">+ Add Book</a></li>
        <li><a href="${pageContext.request.contextPath}/authors/new">+ Add Author</a></li>
    </ul>
</nav>

<div class="container">

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>

    <div class="page-header">
        <h1 class="page-title">All Books</h1>
        <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add New Book</a>
    </div>

    <div class="stats-row">
        <div class="stat-card">
            <span class="stat-label">Total Books</span>
            <span class="stat-value">${books.size()}</span>
        </div>
    </div>

    <div class="card">
        <div class="card-header">Book Records</div>
        <div class="card-body" style="padding:0;">
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Title</th>
                            <th>Genre</th>
                            <th>Published Year</th>
                            <th>ISBN</th>
                            <th>Author</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty books}">
                                <tr>
                                    <td colspan="7" style="text-align:center; padding:2rem; color:#9ca3af;">
                                        No books found. <a href="${pageContext.request.contextPath}/books/new">Add one?</a>
                                    </td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="book" items="${books}" varStatus="loop">
                                    <tr>
                                        <td>${loop.count}</td>
                                        <td><strong>${book.title}</strong></td>
                                        <td><span class="badge badge-genre">${book.genre}</span></td>
                                        <td>${book.publishedYear}</td>
                                        <td style="font-family:monospace; font-size:0.82rem;">${book.isbn}</td>
                                        <td>${book.author.name}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/books/edit/${book.id}"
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
</div>

<div class="footer">Library Management System &copy; 2024</div>
</body>
</html>
