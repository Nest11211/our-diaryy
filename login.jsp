<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Private Diary</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>

<body>

<!-- background symbols -->
<div class="floating-heart">☾</div>
<div class="floating-heart">✧</div>
<div class="floating-heart">✦</div>
<div class="floating-heart">☾</div>
<div class="floating-heart">✧</div>

<div class="login-card">
    <div class="login-title">🗝️ Private Diary</div>
    <div class="login-subtitle">Access with our date · DDMMYY</div>

    <!-- PIN Display -->
    <div class="pin-display">
        <div class="pin-dot" id="dot1"></div>
        <div class="pin-dot" id="dot2"></div>
        <div class="pin-dot" id="dot3"></div>
        <div class="pin-dot" id="dot4"></div>
        <div class="pin-dot" id="dot5"></div>
        <div class="pin-dot" id="dot6"></div>
    </div>

    <!-- Keypad -->
    <div class="keypad">
        <button class="key-button" onclick="addDigit('1')">1</button>
        <button class="key-button" onclick="addDigit('2')">2</button>
        <button class="key-button" onclick="addDigit('3')">3</button>
        <button class="key-button" onclick="addDigit('4')">4</button>
        <button class="key-button" onclick="addDigit('5')">5</button>
        <button class="key-button" onclick="addDigit('6')">6</button>
        <button class="key-button" onclick="addDigit('7')">7</button>
        <button class="key-button" onclick="addDigit('8')">8</button>
        <button class="key-button" onclick="addDigit('9')">9</button>
        <button class="key-button empty"></button>
        <button class="key-button" onclick="addDigit('0')">0</button>
        <button class="key-button delete" onclick="deleteDigit()">⌫</button>
    </div>

    <!-- Hidden Form -->
    <form action="${pageContext.request.contextPath}/login" method="post" id="loginForm">
        <input type="hidden" name="username" value="NestNamkming" />
        <input type="hidden" name="password" id="pinPassword" />
    </form>

    <% if (request.getAttribute("error") != null) { %>
        <div class="error-box" id="errorBox">
            ✖ Invalid access
        </div>
    <% } %>

    <div class="bottom-symbol">☾</div>
</div>

<script>
let pin = '';
const maxLength = 6;

function addDigit(digit) {
    if (pin.length < maxLength) {
        pin += digit;
        updateDisplay();
        if (pin.length === maxLength) {
            setTimeout(submitForm, 300);
        }
    }
}

function deleteDigit() {
    pin = pin.slice(0, -1);
    updateDisplay();
}

function updateDisplay() {
    for (let i = 1; i <= maxLength; i++) {
        document.getElementById('dot' + i)
            .classList.toggle('filled', i <= pin.length);
    }
}

function submitForm() {
    document.getElementById('pinPassword').value = pin;
    document.getElementById('loginForm').submit();
}
</script>

</body>
</html>
