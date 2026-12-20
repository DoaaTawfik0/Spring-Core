<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>AnimeHub | Not Found</title>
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
        <a href="${pageContext.request.contextPath}/anime">Anime Collection</a>
        <a href="${pageContext.request.contextPath}/about">About</a>
    </div>
</nav>

<main class="error-container">

    <div class="error-code">404</div>

    <span class="eyebrow">OOPS! SOMETHING WENT WRONG</span>

    <h1>Anime Not Found</h1>

    <p>
        The anime you're looking for doesn't exist or may have been removed.
        Let's get you back to the collection.
    </p>

    <div class="error-actions">
        <a href="${pageContext.request.contextPath}/anime"
           class="btn btn-primary">
            Back to Collection
        </a>

        <a href="${pageContext.request.contextPath}/home"
           class="btn btn-secondary">
            Go Home
        </a>
    </div>

</main>

<footer class="footer">
    <p>© 2026 AnimeHub. Made for anime lovers.</p>
</footer>

</body>
</html>