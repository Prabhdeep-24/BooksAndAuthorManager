<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Catalog — Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <span class="navbar-brand">&#128218; Library Management</span>
    <ul class="navbar-links">
        <li><a href="${pageContext.request.contextPath}/books/catalog" class="active">Catalog</a></li>
        <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
        <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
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
        <h1 class="page-title">Book Catalog</h1>
        <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add New Book</a>
    </div>

    <p style="margin-bottom:1rem; color:#6b7280; font-size:0.9rem;">
        Showing all books with their author details &mdash; retrieved via an INNER JOIN between
        <strong>books</strong> and <strong>authors</strong>.
    </p>

    <div class="card">
        <div class="card-header">All Books &amp; Authors (Inner Join Result)</div>
        <div class="card-body" style="padding:0;">
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Title</th>
                            <th>Genre</th>
                            <th>Year</th>
                            <th>ISBN</th>
                            <th>Author</th>
                            <th>Nationality</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty bookAuthorList}">
                                <tr>
                                    <td colspan="8" style="text-align:center; padding:2rem; color:#9ca3af;">
                                        No books found. <a href="${pageContext.request.contextPath}/books/new">Add one?</a>
                                    </td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="item" items="${bookAuthorList}" varStatus="loop">
                                    <tr>
                                        <td>${loop.count}</td>
                                        <td><strong>${item.bookTitle}</strong></td>
                                        <td><span class="badge badge-genre">${item.genre}</span></td>
                                        <td>${item.publishedYear}</td>
                                        <td style="font-family:monospace; font-size:0.82rem;">${item.isbn}</td>
                                        <td>${item.authorName}</td>
                                        <td><span class="badge badge-nationality">${item.authorNationality}</span></td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/books/edit/${item.bookId}"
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

<div class="footer">Library Management System &copy; 2024 &mdash; Built with Spring Boot &amp; JPA</div>
</body>
</html>
