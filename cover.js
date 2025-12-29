// เปิดไดอารี่
function openDiary() {
    const book = document.getElementById('bookCover');
    
    // เอฟเฟกต์เปิดหนังสือ
    book.style.transform = 'rotateY(-170deg) scale(0.8)';
    book.style.opacity = '0';
    
    // ไปหน้าไดอารี่หลังจาก animation เสร็จ
    setTimeout(() => {
        // ดึง contextPath จาก JSP
        const contextPath = window.location.pathname.split('/')[1];
        window.location.href = '/' + contextPath + '/diary?page=1';
    }, 800);
}

// สร้างหัวใจลอยเพิ่ม
function createFloatingHearts() {
    const hearts = ['💕', '💖', '💗', '💝', '💓', '🌸', '🌺', '🌷'];
    const existingHearts = document.querySelectorAll('.heart').length;
    
    for (let i = 0; i < 8; i++) {
        if (i >= existingHearts) {
            const heart = document.createElement('div');
            heart.className = 'heart';
            heart.textContent = hearts[i % hearts.length];
            heart.style.top = Math.random() * 90 + '%';
            heart.style.left = Math.random() * 90 + '%';
            heart.style.animationDelay = (i * 2.5) + 's';
            heart.style.fontSize = (25 + Math.random() * 15) + 'px';
            document.body.appendChild(heart);
        }
    }
}

// เรียกใช้เมื่อโหลดหน้า
window.addEventListener('load', () => {
    createFloatingHearts();
    
    const book = document.getElementById('bookCover');
    
    // เอฟเฟกต์ hover
    book.addEventListener('mouseenter', function() {
        this.style.boxShadow = '0 35px 90px rgba(0, 0, 0, 0.5), inset 0 3px 15px rgba(255, 255, 255, 0.4)';
    });
    
    book.addEventListener('mouseleave', function() {
        this.style.boxShadow = '0 25px 70px rgba(0, 0, 0, 0.4), inset 0 3px 15px rgba(255, 255, 255, 0.3), inset 0 -8px 25px rgba(0, 0, 0, 0.2)';
    });
});