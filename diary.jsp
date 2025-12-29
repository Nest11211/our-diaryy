<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Our Diary</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/diary.css">
</head>

<body>

<!-- background decoration -->
<div class="background-hearts">
    <div class="heart-float">✦</div>
    <div class="heart-float">✧</div>
    <div class="heart-float">❀</div>
    <div class="heart-float">✦</div>
    <div class="heart-float">✧</div>
    <div class="heart-float">❀</div>
    <div class="heart-float">✦</div>
</div>

<!-- top menu -->
<div class="top-menu">
    <a href="${pageContext.request.contextPath}/cover" class="menu-btn">
        <span>⌂</span> หน้าปก
    </a>
    <button class="menu-btn add-page" onclick="openModal()">
        <span>✎</span> เพิ่มหน้าใหม่
    </button>
    <a href="${pageContext.request.contextPath}/logout" class="menu-btn">
        <span>⇦</span> ออกจากระบบ
    </a>
</div>

<!-- book -->
<div class="book-container">
    <div class="book">
        <div class="page-spread">

            <!-- left page -->
            <div class="page-left" id="leftPage">
                <span class="page-corner top-left">✿</span>
                <span class="page-corner bottom-left">✿</span>

                <div class="page-content">
                    <c:if test="${page > 1}">
                        <c:set var="leftPage" value="${page - 1}" />

                        <div class="page-date">
                            ${diaryPages[leftPage - 1].date != null ? diaryPages[leftPage - 1].date : ''}
                        </div>

                        <div class="page-title">
                            <span>✦</span>
                            <span>${diaryPages[leftPage - 1].title}</span>
                        </div>

                        <c:if test="${diaryPages[leftPage - 1].imagePath != null}">
                            <img src="${pageContext.request.contextPath}/${diaryPages[leftPage - 1].imagePath}"
                                 class="page-image"
                                 alt="memory" />
                        </c:if>

                        <div class="page-text">
                            ${diaryPages[leftPage - 1].content}
                        </div>

                        <div class="page-number">— ${leftPage} —</div>
                    </c:if>

                    <c:if test="${page == 1}">
                        <div style="flex:1;display:flex;flex-direction:column;justify-content:center;align-items:center;text-align:center;">
                            <div style="font-size:48px;margin-bottom:20px;">❖</div>
                            <h2 style="font-size:32px;margin-bottom:10px;color:#c9a66b;">Our Diary</h2>
                            <p style="font-size:18px;font-style:italic;color:#c9a66b;">
                                shared memories
                            </p>
                            <div style="margin-top:30px;font-size:28px;">✦ ✧ ✦</div>
                        </div>
                    </c:if>
                </div>
            </div>

            <!-- right page -->
            <div class="page-right" id="rightPage">
                <span class="page-corner top-right">✿</span>
                <span class="page-corner bottom-right">✿</span>

                <div class="page-content">
                    <c:if test="${page <= total}">
                        <div class="page-date">
                            ${diary.date != null ? diary.date : ''}
                        </div>

                        <div class="page-title">
                            <span>✦</span>
                            <span>${diary.title}</span>
                        </div>

                        <c:if test="${diary.imagePath != null}">
                            <img src="${pageContext.request.contextPath}/${diary.imagePath}"
                                 class="page-image"
                                 alt="memory" />
                        </c:if>

                        <div class="page-text">
                            ${diary.content}
                        </div>

                        <div class="page-number">— ${page} —</div>
                    </c:if>

                    <c:if test="${page > total}">
                        <div class="end-page">
                            <div style="font-size:48px;margin-bottom:20px;">✧</div>
                            <h2 style="font-size:28px;margin-bottom:15px;">
                                ยังไม่ใช่บทสุดท้าย
                            </h2>
                            <p style="font-size:16px;text-align:center;line-height:1.8;">
                                เรื่องราวของเรายังดำเนินต่อไป<br/>
                                ทุกวันคือหน้าใหม่
                            </p>
                            <div style="margin-top:30px;font-size:26px;">✦ ✧ ✦</div>
                        </div>
                    </c:if>
                </div>
            </div>

        </div>
    </div>
</div>

<!-- add page modal -->
<div class="modal" id="addPageModal">
    <div class="modal-content">
        <button class="modal-close" onclick="closeModal()">×</button>

        <div class="modal-header">
            <h2><span>✧</span> เพิ่มหน้าใหม่</h2>
        </div>

        <form action="${pageContext.request.contextPath}/diary/upload"
              method="post"
              enctype="multipart/form-data">

            <div class="form-group">
                <label>หัวข้อ</label>
                <input type="text" name="title" required />
            </div>

            <div class="form-group">
                <label>วันที่</label>
                <input type="text" name="date" />
            </div>

            <div class="form-group">
                <label>เนื้อหา</label>
                <textarea name="content" rows="4" required></textarea>
            </div>

            <div class="form-group">
                <label>รูปภาพ (ถ้ามี)</label>
                <div class="file-upload">
                    <input type="file" name="image" accept="image/*" onchange="updateFileName(this)" />
                    <div class="file-upload-label">เลือกไฟล์</div>
                    <div class="file-name" id="fileName"></div>
                </div>
            </div>

            <button type="submit" class="submit-btn">บันทึก</button>
        </form>
    </div>
</div>

<script>
    const contextPath = "${pageContext.request.contextPath}";
    const currentPage = ${page};
    const totalPages = ${total};
</script>

<script src="${pageContext.request.contextPath}/js/diary.js"></script>
</body>
</html>
