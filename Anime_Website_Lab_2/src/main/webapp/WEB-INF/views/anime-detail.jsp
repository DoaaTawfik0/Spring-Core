<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>AnimeHub | Anime Details</title>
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

    <div class="breadcrumb">

        <a href="${pageContext.request.contextPath}/anime">
            Anime Collection
        </a>

        <span>/</span>

        <span>Anime Details</span>

    </div>

    <section class="detail-panel">

        <div class="detail-art">

            <c:choose>

                <c:when test="${not empty anime.imagePath}">

                    <img
                        src="${pageContext.request.contextPath}/uploads/${anime.imagePath}"
                        alt="${anime.name}"
                        class="anime-cover">

                </c:when>

                <c:otherwise>

                    <div class="detail-art-placeholder">
                        <span>アニメ</span>
                        <p>ANIME DETAILS</p>
                    </div>

                </c:otherwise>

            </c:choose>

        </div>

        <div class="detail-content">

            <span class="eyebrow">ANIME INFORMATION</span>

            <h1>
                <c:out value="${anime.name}"/>
            </h1>

            <div class="detail-divider"></div>

            <h3>About this Anime</h3>

            <p class="detail-description">
                <c:out value="${anime.description}"/>
            </p>

            <div class="detail-actions">

                <a href="${pageContext.request.contextPath}/anime"
                   class="btn btn-secondary">
                    ← Back to Collection
                </a>

            </div>

        </div>

    </section>

</main>

<footer class="footer">
    <p>© 2026 AnimeHub. Made for anime lovers.</p>
</footer>

</body>
</html>
