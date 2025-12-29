<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ของขวัญสำหรับเธอ</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/gift.css">
</head>

<body>

<div class="floating-heart">♥</div>
<div class="floating-heart">♥</div>
<div class="floating-heart">♥</div>
<div class="floating-heart">♥</div>

<div class="gift-page">

    <div class="gift-container">

        <!-- กล่องของขวัญ -->
        <div class="gift-box" id="giftBox" onclick="openGift()">
            <img src="${pageContext.request.contextPath}/images/Nest001.png"
                 class="gift-body" alt="gift">
        </div>

        <!-- ดอกไม้ -->
        <div class="flowers-surprise" id="flowersSurprise">
            <img src="${pageContext.request.contextPath}/images/Nest005-Photoroom.png"
                 class="flower big">

        <!-- ข้อความ -->
        <div class="gift-message" id="giftMessage">
            <div class="message-title">ดอกไม้สำหรับเธอ</div>
            <div class="message-text">
                ขอบคุณนะที่อยู่ด้วยกันมานานขนาดนี้<br>
                รักเธอมากๆนะ<br>
                <strong style="color:#ff69b4;font-size:22px;">
                    We will be together forever 🤍
                </strong>
            </div>

            <a href="${pageContext.request.contextPath}/diary?page=1"
               class="back-button">
                กลับไปอ่านใหม่
            </a>
        </div>

    </div>
</div>

<script src="${pageContext.request.contextPath}/js/gift.js"></script>
</body>
</html>
