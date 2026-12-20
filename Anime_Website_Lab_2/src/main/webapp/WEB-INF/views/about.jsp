<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>AnimeHub | About</title>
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
        <a class="active" href="${pageContext.request.contextPath}/about">About</a>
    </div>
</nav>

<main class="page-container">

    <section class="page-heading">
        <span class="eyebrow">OUR STORY</span>
        <h1>About <span>AnimeHub</span></h1>
        <p>More than a collection. A place for anime enthusiasts.</p>
    </section>

    <section class="about-panel">
        <div class="about-symbol">アニメ</div>

        <div class="about-content">
            <h2>Welcome to AnimeHub</h2>

            <p>
                AnimeHub is a simple anime management platform designed
                to help anime lovers organize and explore their favorite titles.
            </p>

            <p>
                Our goal is to provide a clean and enjoyable experience
                where users can browse anime information, view individual
                details, and manage their collections.
            </p>

            <a href="${pageContext.request.contextPath}/anime"
               class="btn btn-primary">
                Explore Anime →
            </a>
        </div>
    </section>

    <section class="about-values">
        <div class="value-card">
            <h3>Our Mission</h3>
            <p>Make anime collection management simple and accessible.</p>
        </div>

        <div class="value-card">
            <h3>Our Vision</h3>
            <p>Create a welcoming space for anime fans and enthusiasts.</p>
        </div>
    </section>

</main>

<footer class="footer">
    <p>© 2026 AnimeHub. Made for anime lovers.</p>
</footer>

</body>
</html>