package com.springboot.repository;

import com.springboot.model.DiaryPage;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DiaryRepository {

    private final List<DiaryPage> pages = List.of(
        new DiaryPage("หน้าแรก", "วันนี้คือวันที่เราเริ่มเขียนเรื่องของเรา 🤍"),
        new DiaryPage("วันแรกที่เจอ", "วันนั้นยังจำได้ดีเลย ตอนที่เห็นเธอครั้งแรก หัวใจเต้นแรงมาก"),
        new DiaryPage("วันที่ตัดสินใจคบ", "มันชัดเจนมากว่าคือเธอ ไม่มีใครเหมือนเธออีกแล้ว"),
        new DiaryPage("ทุกความทรงจำ", "ไม่ว่าจะสุขหรือทุกข์ เธออยู่เสมอ เราผ่านมาด้วยกันทุกอย่าง"),
        new DiaryPage("ถึงอนาคต", "ขอแค่มีเธอไปด้วยกัน นั่นก็เพียงพอแล้ว 💕")
    );

    public int count() {
        return pages.size();
    }

    public DiaryPage findByPage(int page) {
        if (page < 1 || page > pages.size()) {
            return new DiaryPage("ไม่พบหน้า", "หน้าที่คุณต้องการไม่มีอยู่ในไดอารี่");
        }
        return pages.get(page - 1);
    }

    public List<DiaryPage> findAll() {
        return pages;
    }
}