<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Our Diary</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/cover.css">
</head>

<body>

<!-- floating symbols (สุภาพ ไม่เด็ก) -->
<div class="heart" style="top:10%;left:15%">✦</div>
<div class="heart" style="top:70%;left:80%">✧</div>
<div class="heart" style="top:40%;left:5%">☾</div>
<div class="heart" style="top:20%;left:90%">✦</div>

<!-- book cover -->
<div class="book-cover" id="bookCover" onclick="openDiary()">

    <!-- couple photo -->
    <div class="cover-photo-wrapper">
        <img src="${pageContext.request.contextPath}/images/nnnn.jpg"
             class="cover-photo"
             alt="Our Memory">
    </div>

    <h1 class="cover-title">Our Diary</h1>
    <p class="cover-subtitle">Shared memories</p>

    <div class="cover-heart">✦ ✧ ✦</div>

    <div class="cover-hint">Click to open</div>
</div>

<script src="${pageContext.request.contextPath}/js/cover.js"></script>
</body>
</html>
