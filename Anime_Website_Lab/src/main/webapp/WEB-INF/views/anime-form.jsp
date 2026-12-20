<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <title>AnimeHub | Add Anime</title>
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

    <section class="form-section">

        <div class="form-heading">
            <span class="eyebrow">EXPAND YOUR LIBRARY</span>
            <h1>Add New <span>Anime</span></h1>
            <p>Fill in the information below to add a new anime.</p>
        </div>

        <div class="form-panel">

            <form:form modelAttribute="anime"
                       method="post"
                       action="${pageContext.request.contextPath}/anime">

                <div class="form-group">
                    <label for="name">Anime Name</label>

                    <form:input path="name"
                                id="name"
                                placeholder="Enter anime name"
                                cssClass="form-input"/>

                    <form:errors path="name" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label for="description">Description</label>

                    <form:textarea path="description"
                                   id="description"
                                   placeholder="Write a short description..."
                                   cssClass="form-input form-textarea"
                                   rows="5"/>

                    <form:errors path="description" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label for="photoUrl">Anime Photo URL</label>

                    <form:input path="photoUrl"
                                id="photoUrl"
                                type="url"
                                placeholder="https://example.com/anime.jpg"
                                cssClass="form-input"/>

                    <form:errors path="photoUrl" cssClass="field-error"/>

                    <small class="form-hint">
                        Enter a direct URL to the anime cover image.
                    </small>
                </div>

                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">
                        Save Anime →
                    </button>

                    <a href="${pageContext.request.contextPath}/anime"
                       class="btn btn-secondary">
                        Cancel
                    </a>
                </div>

            </form:form>

        </div>

    </section>

</main>

<footer class="footer">
    <p>© 2026 AnimeHub. Made for anime lovers.</p>
</footer>

</body>
</html>
