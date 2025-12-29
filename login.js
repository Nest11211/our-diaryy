// สร้างหัวใจลอยเพิ่มเติม
function createMoreHearts() {
    const hearts = ['💕', '💖', '💗', '💝', '💓', '🌸', '🌺', '💐'];
    
    for (let i = 0; i < 5; i++) {
        const heart = document.createElement('div');
        heart.className = 'floating-heart';
        heart.textContent = hearts[Math.floor(Math.random() * hearts.length)];
        heart.style.top = Math.random() * 100 + '%';
        heart.style.left = Math.random() * 100 + '%';
        heart.style.animationDelay = (i * 2) + 's';
        heart.style.fontSize = (20 + Math.random() * 15) + 'px';
        document.body.appendChild(heart);
    }
}

// เรียกใช้เมื่อโหลดหน้า
window.addEventListener('load', () => {
    createMoreHearts();
    
    // เอฟเฟกต์กับ input
    const inputs = document.querySelectorAll('input');
    inputs.forEach(input => {
        input.addEventListener('focus', function() {
            this.style.transform = 'scale(1.02)';
        });
        
        input.addEventListener('blur', function() {
            this.style.transform = 'scale(1)';
        });
    });
});