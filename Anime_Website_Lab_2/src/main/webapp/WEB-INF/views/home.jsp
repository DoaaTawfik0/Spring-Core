<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>AnimeHub | Home</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="${pageContext.request.contextPath}/home" class="logo">
        Anime<span>Hub</span>
    </a>

    <div class="nav-links">
        <a class="active" href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/anime">Anime Collection</a>
        <a href="${pageContext.request.contextPath}/about">About</a>
    </div>
</nav>

<main class="hero">
    <div class="hero-content">
        <span class="eyebrow">YOUR ANIME UNIVERSE</span>

        <h1>
            Discover Your Next
            <span>Favorite Anime.</span>
        </h1>

        <p>
            Welcome to AnimeHub, your personal space to explore,
            discover, and manage your favorite anime collection.
        </p>

        <div class="hero-actions">
            <a href="${pageContext.request.contextPath}/anime"
               class="btn btn-primary">
                Explore Collection →
            </a>

            <a href="${pageContext.request.contextPath}/about"
               class="btn btn-secondary">
                Learn More
            </a>
        </div>
    </div>

    <div class="hero-decoration">
        <div class="hero-circle">
            <span>アニメ</span>
            <p>ANIME HUB</p>
        </div>
    </div>
</main>

<section class="features container">
    <div class="section-heading">
        <span class="eyebrow">EXPLORE MORE</span>
        <h2>Everything in One Place</h2>
        <p>A simple and organized way to manage your anime collection.</p>
    </div>

    <div class="feature-grid">
        <div class="feature-card">
            <div class="feature-icon">✦</div>
            <h3>Discover</h3>
            <p>Explore anime titles and discover new stories.</p>
        </div>

        <div class="feature-card">
            <div class="feature-icon">▤</div>
            <h3>Organize</h3>
            <p>Keep your anime collection organized in one place.</p>
        </div>

        <div class="feature-card">
            <div class="feature-icon">♡</div>
            <h3>Enjoy</h3>
            <p>Keep track of the anime titles you love.</p>
        </div>
    </div>
</section>

<footer class="footer">
    <p>© 2026 AnimeHub. Made for anime lovers.</p>
</footer>

</body>
</html>