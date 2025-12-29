// ป้องกันการคลิกซ้ำเร็ว
let isAnimating = false;

// คลิกหน้าขวา = ไปหน้าหน้า
document.getElementById('rightPage').addEventListener('click', function(e) {
    if (isAnimating) {
        e.stopPropagation();
        return;
    }
    
    turnPageForward();
});

// คลิกหน้าซ้าย = กลับหน้าก่อน
document.getElementById('leftPage').addEventListener('click', function(e) {
    if (isAnimating) {
        e.stopPropagation();
        return;
    }
    
    turnPageBack();
});

// ฟังก์ชันเปิดหน้าถัดไป
function turnPageForward() {
    // ถ้าเป็นหน้าสุดท้าย ให้ไปหน้าของขวัญ
    if (currentPage >= totalPages) {
        // Animation เปิดหน้า
        isAnimating = true;
        const rightPage = document.getElementById('rightPage');
        rightPage.classList.add('turning');
        
        setTimeout(() => {
            window.location.href = contextPath + '/gift';
        }, 800);
        return;
    }
    
    isAnimating = true;
    const rightPage = document.getElementById('rightPage');
    rightPage.classList.add('turning');
    
    setTimeout(() => {
        window.location.href = contextPath + '/diary?page=' + (currentPage + 1);
    }, 800);
    
    setTimeout(() => { isAnimating = false; }, 1000);
}

// ฟังก์ชันกลับหน้าก่อน
function turnPageBack() {
    if (currentPage <= 1) {
        alert('📖 นี่คือหน้าแรกแล้ว!');
        return;
    }
    
    isAnimating = true;
    const leftPage = document.getElementById('leftPage');
    leftPage.classList.add('turning-back');
    
    setTimeout(() => {
        window.location.href = contextPath + '/diary?page=' + (currentPage - 1);
    }, 800);
    
    setTimeout(() => { isAnimating = false; }, 1000);
}

// Modal functions
function openModal() {
    document.getElementById('addPageModal').classList.add('active');
}

function closeModal() {
    document.getElementById('addPageModal').classList.remove('active');
}

// ปิด modal เมื่อคลิกนอก content
document.getElementById('addPageModal').addEventListener('click', function(e) {
    if (e.target === this) {
        closeModal();
    }
});

// แสดงชื่อไฟล์ที่เลือก
function updateFileName(input) {
    const fileName = document.getElementById('fileName');
    if (input.files.length > 0) {
        fileName.textContent = '✓ ' + input.files[0].name;
        fileName.style.color = '#ff69b4';
    } else {
        fileName.textContent = '';
    }
}

// ฟังก์ชันเปิดของขวัญ (ต้องอยู่ใน global scope)
window.openGift = function() {
    const giftBox = document.getElementById('giftBox');
    const flowersSurprise = document.getElementById('flowersSurprise');
    const giftMessage = document.getElementById('giftMessage');
    
    // ป้องกันคลิกซ้ำ
    if (giftBox && giftBox.classList.contains('opened')) return;
    
    console.log('🎁 เปิดกล่องของขวัญ!');
    
    // เปิดกล่อง
    if (giftBox) giftBox.classList.add('opened');
    
    // แสดงดอกไม้หลังจาก 0.6 วินาที
    setTimeout(() => {
        if (flowersSurprise) {
            flowersSurprise.classList.add('show');
            console.log('💐 ดอกไม้โผล่!');
        }
    }, 600);
    
    // แสดงข้อความหลังจาก 1.5 วินาที
    setTimeout(() => {
        if (giftMessage) {
            giftMessage.classList.add('show');
            console.log('💕 ข้อความปรากฏ!');
        }
    }, 1500);
    
    // เล่น confetti
    playConfetti();
};

// เอฟเฟกต์ confetti
function playConfetti() {
    const colors = ['#ff69b4', '#ff1493', '#ffc0cb', '#ffb6c1', '#ff85c1'];
    
    for (let i = 0; i < 50; i++) {
        setTimeout(() => {
            createConfetti(colors[Math.floor(Math.random() * colors.length)]);
        }, i * 40);
    }
}

function createConfetti(color) {
    const confetti = document.createElement('div');
    confetti.style.position = 'fixed';
    confetti.style.width = '12px';
    confetti.style.height = '12px';
    confetti.style.backgroundColor = color;
    confetti.style.left = Math.random() * 100 + '%';
    confetti.style.top = '-20px';
    confetti.style.opacity = '1';
    confetti.style.borderRadius = Math.random() > 0.5 ? '50%' : '0';
    confetti.style.pointerEvents = 'none';
    confetti.style.zIndex = '9999';
    confetti.style.boxShadow = '0 0 10px ' + color;
    
    document.body.appendChild(confetti);
    
    const duration = 2500 + Math.random() * 1500;
    const startTime = Date.now();
    const startLeft = parseFloat(confetti.style.left);
    const drift = (Math.random() - 0.5) * 30;
    
    function animate() {
        const elapsed = Date.now() - startTime;
        const progress = elapsed / duration;
        
        if (progress < 1) {
            confetti.style.top = (progress * 110) + '%';
            confetti.style.left = (startLeft + Math.sin(progress * Math.PI * 2) * drift) + '%';
            confetti.style.opacity = 1 - progress;
            confetti.style.transform = 'rotate(' + (progress * 720) + 'deg)';
            requestAnimationFrame(animate);
        } else {
            if (document.body.contains(confetti)) {
                document.body.removeChild(confetti);
            }
        }
    }
    
    animate();
}

// Keyboard navigation
document.addEventListener('keydown', function(e) {
    if (document.getElementById('addPageModal').classList.contains('active')) {
        return; // ไม่ทำงานถ้า modal เปิดอยู่
    }
    
    if (e.key === 'ArrowRight' || e.key === 'Enter' || e.key === ' ') {
        e.preventDefault();
        turnPageForward();
    } else if (e.key === 'ArrowLeft' || e.key === 'Backspace') {
        e.preventDefault();
        turnPageBack();
    }
});