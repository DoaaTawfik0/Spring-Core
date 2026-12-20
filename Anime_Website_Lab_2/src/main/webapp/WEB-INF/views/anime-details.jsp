<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>AnimeHub | Collection</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="${pageContext.request.contextPath}/home" class="logo">
        Anime<span>Hub</span>
    </a>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a class="active" href="${pageContext.request.contextPath}/anime">
            Anime Collection
        </a>
        <a href="${pageContext.request.contextPath}/about">About</a>
    </div>
</nav>

<main class="page-container">

    <section class="page-heading collection-heading">

        <div>
            <span class="eyebrow">YOUR LIBRARY</span>
            <h1>Anime <span>Collection</span></h1>
            <p>Explore all the anime available in your collection.</p>
        </div>

        <a href="${pageContext.request.contextPath}/anime/new"
           class="btn btn-primary">
            + Add Anime
        </a>

    </section>

    <section class="collection-panel">

        <div class="collection-header">

            <div>
                <h2>All Anime</h2>
                <p>Browse your available titles.</p>
            </div>

            <span class="count-badge">
                <c:out value="${animeList.size()}"/> Titles
            </span>

        </div>

        <c:choose>

            <c:when test="${not empty animeList}">

                <div class="table-wrapper">

                    <table class="anime-table">

                        <thead>
                        <tr>
                            <th>Cover</th>
                            <th>Anime Name</th>
                            <th>Description</th>
                            <th>Action</th>
                        </tr>
                        </thead>

                        <tbody>

                        <c:forEach var="anime" items="${animeList}">

                            <tr>

                                <td>

                                    <c:choose>

                                        <c:when test="${not empty anime.imagePath}">

                                            <img
                                                src="${pageContext.request.contextPath}/uploads/${anime.imagePath}"
                                                alt="${anime.name}"
                                                class="anime-thumbnail">

                                        </c:when>

                                        <c:otherwise>

                                            <div class="anime-thumbnail-placeholder">
                                                アニメ
                                            </div>

                                        </c:otherwise>

                                    </c:choose>

                                </td>

                                <td class="anime-name">
                                    <c:out value="${anime.name}"/>
                                </td>

                                <td class="description-cell">
                                    <c:out value="${anime.description}"/>
                                </td>

                                <td>

                                    <a class="details-link"
                                       href="${pageContext.request.contextPath}/anime/${anime.id}">
                                        View Details →
                                    </a>

                                </td>

                            </tr>

                        </c:forEach>

                        </tbody>

                    </table>

                </div>

            </c:when>

            <c:otherwise>

                <div class="empty-state">

                    <div class="empty-icon">✧</div>

                    <h2>Your collection is empty</h2>

                    <p>There are no anime titles available yet.</p>

                    <a href="${pageContext.request.contextPath}/anime/new"
                       class="btn btn-primary">
                        Add Your First Anime
                    </a>

                </div>

            </c:otherwise>

        </c:choose>

    </section>

</main>

<footer class="footer">
    <p>© 2026 AnimeHub. Made for anime lovers.</p>
</footer>

</body>
</html>
